package com.shopme.common.entity;

import javax.persistence.Transient;
import java.util.HashSet;
import java.util.Set;
import javax.persistence.Id;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;

@Entity
@Table(name = "categories")
public class Category {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	@Column(length = 128, nullable = false, unique = true)
	private String name;
	
	@Column(length = 64, nullable = false, unique = true)
	private  String alias;
	
	private boolean enabled;
	
	@Column(length = 128, nullable = false)
	private String image;
	
	@OneToOne
	@JoinColumn(name = "parent_id")
	private Category parent;
	
	@OneToMany(mappedBy = "parent")
	//@OneToMany(mappedBy = "parent", fetch = FetchType.EAGER)
	private Set<Category> children = new HashSet<>();

	
	public Category() {
		
	}
	
	public Category(String name) {
		this.name = name;
		this.alias = name;
		this.image ="default.png";
	}
 
	public Category(Integer Id) {
		this.id=Id;
	}
	
	public Category(String name, Category parent) {
		this(name);
		this.parent =  parent;
	}
	
//	public Category(Integer id2, String name2) {
//		this.Id=id2;
//		this.name=name2;
//	}
	
	public static Category copyIdAndName(Category category) {
		Category newCategory =  new Category();
		newCategory.setName(category.getName());
		newCategory.setId(category.getId());
		
		return newCategory;
	}

	public static Category copyIdAndName(Integer id, String name) {
		Category newCategory =  new Category();
		newCategory.setName(name);
		newCategory.setId(id);
		
		return newCategory;
	}
	
	public static Category copyFull(Category category) {
		Category copyCategory =  new Category();
		copyCategory.setId(category.getId());
		copyCategory.setName(category.getName());
		copyCategory.setImage(category.getImage());
		copyCategory.setAlias(category.getAlias());
		copyCategory.setEnabled(category.isEnabled());
		copyCategory.setHasChildren(category.getChildren().size() > 0);
		
		
		return copyCategory;
	}
	
	public static Category copyFull(Category category, String name) {
		Category copyCategory = Category.copyFull(category);
		copyCategory.setName(name);
		
		return copyCategory;
	}
	
	
	
	public Category(Integer id, String name, String alias) {
		super();
		this.id = id;
		this.name = name;
		this.alias = alias;
	}

	public Integer getId() {
		return this.id;
	}
	
	public void setId(Integer id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAlias() {
		return alias;
	}

	public void setAlias(String alias) {
		this.alias = alias;
	}

	public boolean isEnabled() {
		return enabled;
	}

	public void setEnabled(boolean enabled) {
		this.enabled = enabled;
	}

	public String getImage() {
		return image;
	}

	public void setImage(String image) {
		this.image = image;
	}

	public Category getParent() {
		return parent;
	}

	public void setParent(Category parent) {
		this.parent = parent;
	}

	public Set<Category> getChildren() {
		return children;
	}

	public void setChildren(Set<Category> children) {
		this.children = children;
	}
	
	@Transient
	public String getImagePath() {
		if(this.id == null) return  "/images/image-thumbnail.png";
		return "/category-images/" + this.id +  "/" + this.image;
	}
	
	public boolean isHasChildren() {
		return hasChildren;
	}

	public void setHasChildren(boolean hasChildren) {
		this.hasChildren = hasChildren;
	}
	@Transient
	private boolean hasChildren;
	
	@Override
	public String toString() {
		return name;
	}
}

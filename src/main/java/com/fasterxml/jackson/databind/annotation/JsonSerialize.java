package com.fasterxml.jackson.databind.annotation;

import com.fasterxml.jackson.databind.JsonSerializer;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import p000X.AbstractC72453Ul;
import p000X.EnumC680038b;
import p000X.EnumC680138c;

@Target({ElementType.ANNOTATION_TYPE, ElementType.METHOD, ElementType.FIELD, ElementType.TYPE, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
/* loaded from: classes2.dex */
public @interface JsonSerialize {
    /* renamed from: as */
    Class m403as() default Void.class;

    Class contentAs() default Void.class;

    Class contentConverter() default AbstractC72453Ul.class;

    Class contentUsing() default JsonSerializer.None.class;

    Class converter() default AbstractC72453Ul.class;

    @Deprecated
    EnumC680038b include() default EnumC680038b.DEFAULT_INCLUSION;

    Class keyAs() default Void.class;

    Class keyUsing() default JsonSerializer.None.class;

    Class nullsUsing() default JsonSerializer.None.class;

    EnumC680138c typing() default EnumC680138c.DEFAULT_TYPING;

    Class using() default JsonSerializer.None.class;
}

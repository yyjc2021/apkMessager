package com.fasterxml.jackson.databind.annotation;

import com.fasterxml.jackson.databind.JsonDeserializer;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import p000X.AbstractC72453Ul;
import p000X.C36U;

@Target({ElementType.ANNOTATION_TYPE, ElementType.METHOD, ElementType.FIELD, ElementType.TYPE, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
/* loaded from: classes2.dex */
public @interface JsonDeserialize {
    /* renamed from: as */
    Class m402as() default Void.class;

    Class builder() default Void.class;

    Class contentAs() default Void.class;

    Class contentConverter() default AbstractC72453Ul.class;

    Class contentUsing() default JsonDeserializer.None.class;

    Class converter() default AbstractC72453Ul.class;

    Class keyAs() default Void.class;

    Class keyUsing() default C36U.class;

    Class using() default JsonDeserializer.None.class;
}

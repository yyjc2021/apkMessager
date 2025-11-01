package com.fasterxml.jackson.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import p000X.EnumC38671lo;

@Target({ElementType.ANNOTATION_TYPE, ElementType.METHOD, ElementType.FIELD, ElementType.TYPE, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
/* loaded from: classes2.dex */
public @interface JsonInclude {
    EnumC38671lo content() default EnumC38671lo.ALWAYS;

    Class contentFilter() default Void.class;

    EnumC38671lo value() default EnumC38671lo.ALWAYS;

    Class valueFilter() default Void.class;
}

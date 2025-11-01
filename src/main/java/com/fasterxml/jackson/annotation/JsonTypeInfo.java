package com.fasterxml.jackson.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import p000X.EnumC679938a;
import p000X.PeW;
import p000X.PfH;

@Target({ElementType.ANNOTATION_TYPE, ElementType.TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
/* loaded from: classes2.dex */
public @interface JsonTypeInfo {
    Class defaultImpl() default JsonTypeInfo.class;

    PeW include() default PeW.PROPERTY;

    String property() default "";

    EnumC679938a requireTypeIdForSubtypes() default EnumC679938a.A00;

    PfH use();

    boolean visible() default false;
}

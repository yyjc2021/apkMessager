package com.fasterxml.jackson.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import p000X.AnonymousClass588;
import p000X.EnumC38811m2;
import p000X.EnumC679938a;

@Target({ElementType.ANNOTATION_TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
/* loaded from: classes2.dex */
public @interface JsonFormat {
    EnumC679938a lenient() default EnumC679938a.A00;

    String locale() default "##default";

    String pattern() default "";

    EnumC38811m2 shape() default EnumC38811m2.ANY;

    String timezone() default "##default";

    AnonymousClass588[] with() default {};

    AnonymousClass588[] without() default {};
}

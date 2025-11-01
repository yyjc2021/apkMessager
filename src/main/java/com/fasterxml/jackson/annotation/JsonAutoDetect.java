package com.fasterxml.jackson.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import p000X.EnumC38711ls;

@Target({ElementType.ANNOTATION_TYPE, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
/* loaded from: classes3.dex */
public @interface JsonAutoDetect {
    EnumC38711ls creatorVisibility() default EnumC38711ls.DEFAULT;

    EnumC38711ls fieldVisibility() default EnumC38711ls.DEFAULT;

    EnumC38711ls getterVisibility() default EnumC38711ls.DEFAULT;

    EnumC38711ls isGetterVisibility() default EnumC38711ls.DEFAULT;

    EnumC38711ls setterVisibility() default EnumC38711ls.DEFAULT;
}

package com.facebook.litho.annotations;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import p000X.EnumC680238d;

/* JADX WARN: Method from annotation default annotation not found: dynamic */
/* JADX WARN: Method from annotation default annotation not found: isCommonProp */
/* JADX WARN: Method from annotation default annotation not found: optional */
/* JADX WARN: Method from annotation default annotation not found: overrideCommonPropBehavior */
@Retention(RetentionPolicy.RUNTIME)
/* loaded from: classes2.dex */
public @interface Prop {
    String docString() default "";

    EnumC680238d resType() default EnumC680238d.NONE;

    String varArg() default "";
}

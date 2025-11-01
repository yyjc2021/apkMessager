package p000X;

import android.app.Dialog;
import com.facebook.common.hiddenapis2.ApiExemption;
import java.lang.reflect.Field;

/* renamed from: X.7BD, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C7BD {
    public final Field A00;
    public final Field A01;
    public final Field A02;
    public final boolean A03;

    /* JADX WARN: Removed duplicated region for block: B:16:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C7BD() {
        Field fieldA0s;
        Field fieldA0s2;
        Field fieldA0s3;
        boolean z;
        ApiExemption.removeRestriction_DO_NOT_USE();
        try {
            fieldA0s = AnonymousClass001.A0s(Dialog.class, "mCancelMessage");
        } catch (Throwable unused) {
            fieldA0s = null;
        }
        this.A00 = fieldA0s;
        try {
            fieldA0s2 = AnonymousClass001.A0s(Dialog.class, "mDismissMessage");
        } catch (Throwable unused2) {
            fieldA0s2 = null;
        }
        this.A01 = fieldA0s2;
        try {
            fieldA0s3 = AnonymousClass001.A0s(Dialog.class, "mShowMessage");
        } catch (Throwable unused3) {
            fieldA0s3 = null;
        }
        this.A02 = fieldA0s3;
        if (fieldA0s == null || fieldA0s2 == null) {
            z = false;
        } else {
            z = true;
            if (fieldA0s3 == null) {
            }
        }
        this.A03 = z;
    }
}

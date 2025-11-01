package p000X;

import android.text.TextUtils;
import java.util.Locale;

/* renamed from: X.1wP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C43901wP extends C4LB {
    public static final C43901wP A00 = new C43901wP(null);

    public C43901wP() {
        super(null);
    }

    @Override // p000X.C4LB
    public boolean A00() {
        return TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1;
    }
}

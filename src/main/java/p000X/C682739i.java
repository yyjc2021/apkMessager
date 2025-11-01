package p000X;

import com.google.android.gms.common.api.Status;

/* renamed from: X.39i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public class C682739i extends Exception {

    @Deprecated
    public final Status mStatus;

    /* JADX WARN: Illegal instructions before constructor call */
    public C682739i(Status status) {
        int i = status.A00;
        String str = status.A03;
        super(AbstractC10760Rg.A0E(i, ": ", str == null ? "" : str));
        this.mStatus = status;
    }
}

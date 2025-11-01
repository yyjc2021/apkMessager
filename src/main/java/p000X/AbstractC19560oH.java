package p000X;

import com.facebook.errorreporting.field.ReportFieldBase;

/* renamed from: X.0oH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC19560oH extends ReportFieldBase {
    public final int maxLength;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC19560oH(int i, String str, boolean z, int i2) {
        super(i, str, z);
        C24750yX.A0G(str, 2);
        this.maxLength = i2;
    }

    public final int getMaxLength() {
        return this.maxLength;
    }
}

package p000X;

import com.google.common.base.MoreObjects;
import java.util.List;

/* renamed from: X.5Da, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C109835Da implements InterfaceC162297iV {
    public final CharSequence A00;
    public final List A01;

    public C109835Da(CharSequence charSequence, List list) {
        C24750yX.A0G(charSequence, 1);
        this.A00 = charSequence;
        this.A01 = list;
    }

    @Override // p000X.InterfaceC162297iV
    public boolean Bao(InterfaceC162297iV interfaceC162297iV) {
        if (!(interfaceC162297iV instanceof C109835Da)) {
            return false;
        }
        C109835Da c109835Da = (C109835Da) interfaceC162297iV;
        return C24750yX.areEqual(this.A00, c109835Da.A00) && C24750yX.areEqual(this.A01, c109835Da.A01);
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("text", this.A00);
        stringHelper.add("profilePicUrls", this.A01.toString());
        return C24750yX.A03(stringHelper);
    }
}

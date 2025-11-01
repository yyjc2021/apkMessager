package p000X;

import android.content.Intent;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.5AU, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5AU implements InterfaceC163557ke {
    public Intent A00;
    public EnumC34141dR A01;
    public UBW A02;
    public InterfaceC165347no A03;
    public MigColorScheme A04;
    public String A05;
    public String A06;

    @Override // p000X.InterfaceC163557ke
    public boolean Bak(InterfaceC163557ke interfaceC163557ke) {
        if (!(interfaceC163557ke instanceof C5AU)) {
            return false;
        }
        C5AU c5au = (C5AU) interfaceC163557ke;
        if (getId() != c5au.getId() || !C24750yX.areEqual(this.A06, c5au.A06) || !C24750yX.areEqual(this.A05, c5au.A05) || !C24750yX.areEqual(this.A04, c5au.A04) || this.A01 != c5au.A01) {
            return false;
        }
        InterfaceC165347no interfaceC165347no = this.A03;
        InterfaceC165347no interfaceC165347no2 = c5au.A03;
        if (interfaceC165347no != interfaceC165347no2) {
            return (interfaceC165347no == null || interfaceC165347no2 == null || !interfaceC165347no.Bam(interfaceC165347no2)) ? false : true;
        }
        return true;
    }

    @Override // p000X.InterfaceC163557ke
    public long getId() {
        return C0CV.A00(C5AU.class, this.A06);
    }
}

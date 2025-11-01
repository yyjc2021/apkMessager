package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class C5Z extends AbstractC191338zW {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C0K4 A08;

    private final BS0 A00() {
        if (((Ff3) C273418w.A0D(this.A02)).A00()) {
            return null;
        }
        if (!((C40531pn) ((C49W) AbstractC29061Hl.A04(this.A00, this.A01, 65713))).A0N) {
            return null;
        }
        return new BS0((EnumC34141dR) null, (EnumC34131dQ) null, (Boolean) null, C0RG.A06, (Integer) null, A02(2132032135, C18N.A1Z()), (String) null, 124);
    }

    public static C209649yE A01(C5Z c5z) {
        return (C209649yE) c5z.A08.getValue();
    }

    private final String A02(int i, Object... objArr) {
        String string = ((InterfaceC30183EBz) A0V().get()).getContext().getString(i, Arrays.copyOf(objArr, 0));
        C24750yX.A0C(string);
        return string;
    }

    public static final void A03(C5Z c5z) {
        BTP btp;
        List listA07;
        ArrayList arrayList;
        if (c5z.A0V().isPresent()) {
            if (((C40611px) C273418w.A0D(c5z.A07)).A0I() && ((C40611px) C273418w.A0D(c5z.A07)).A0F()) {
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                btp = new BTP(c5z.A02(2132032133, new Object[0]), AbstractC93734aB.A1E(new BS0[]{A01(c5z).A00(), A01(c5z).A02(), A01(c5z).A01()}), 4);
                arrayList = arrayListA0t;
            } else {
                if (!((C40611px) C273418w.A0D(c5z.A07)).A0I()) {
                    listA07 = C24750yX.A07(new BTP((String) null, AbstractC22359AkK.A13(new BS0[]{A01(c5z).A00(), A01(c5z).A02(), A01(c5z).A01(), c5z.A00()}), 6));
                    boolean zA0I = ((C40611px) C273418w.A0D(c5z.A07)).A0I();
                    boolean zA00 = ((Ff3) C273418w.A0D(c5z.A02)).A00();
                    BW3 bw3 = new BW3();
                    bw3.A01 = zA0I;
                    bw3.A00 = listA07;
                    bw3.A02 = zA00;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c5z.A0a(bw3);
                }
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                btp = new BTP(c5z.A02(2132032133, new Object[0]), AbstractC93734aB.A1E(new BS0[]{A01(c5z).A00(), A01(c5z).A02(), A01(c5z).A01(), c5z.A00()}), 4);
                arrayList = arrayListA0t2;
            }
            arrayList.add(btp);
            listA07 = arrayList;
            boolean zA0I2 = ((C40611px) C273418w.A0D(c5z.A07)).A0I();
            boolean zA002 = ((Ff3) C273418w.A0D(c5z.A02)).A00();
            BW3 bw32 = new BW3();
            bw32.A01 = zA0I2;
            bw32.A00 = listA07;
            bw32.A02 = zA002;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c5z.A0a(bw32);
        }
    }

    @Override // p000X.C8r3
    public void A0W() {
        A01(this).A04();
    }

    @Override // p000X.C8r3
    public /* bridge */ /* synthetic */ void A0Y(InterfaceC21975AdY interfaceC21975AdY) {
        C24750yX.A0G(interfaceC21975AdY, 0);
        A01(this).A03();
        A03(this);
    }

    @Override // p000X.AbstractC191338zW
    public String A0b() {
        return "HaloSettingsPresenter";
    }
}

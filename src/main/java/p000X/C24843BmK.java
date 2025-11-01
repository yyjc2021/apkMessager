package p000X;

import android.text.InputFilter;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.DexStore;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.p116ui.emoji.model.Emoji;
import com.google.common.collect.ImmutableList;
import java.lang.ref.WeakReference;
import java.util.BitSet;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.BmK, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24843BmK extends C1H4 {
    public int A00;
    public C0X0 A01;
    public FbUserSession A02;
    public C57162hE A03;
    public C29X A04;
    public EA9 A05;
    public C26917Clg A06;
    public MigColorScheme A07;
    public InterfaceC36401HRb A08;
    public Emoji A09;
    public ImmutableList A0A;
    public CharSequence A0B;
    public WeakReference A0C;
    public boolean A0D;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1GB c1gbA0P;
        C1GB c1gbA0H;
        FbUserSession fbUserSession;
        C32014Exa c32014Exa;
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29328Dqr.A00);
        InterfaceC77103i2 interfaceC77103i2A0x = AbstractC165627oS.A0x();
        AbstractC272018e.A05(69163);
        ImmutableList immutableList = this.A0A;
        int size = immutableList.size();
        C29Y c29y = C29X.A02;
        MigColorScheme migColorScheme = this.A07;
        C29X c29xA00 = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(C0RG.A00, AbstractC165607oQ.A0f(migColorScheme.BHB()), 2)).A00(this.A04);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (this.A0D) {
            c1gbA0P = AbstractC22352AkD.A0P();
        } else {
            c1gbA0P = new C25126Bqt(null, migColorScheme, EnumC93924aW.A02, EnumC34121dP.A02, this.A08, null, c2h4A0V.A00.A0E.A0C(2132025047), null, 0, true, false, false, false);
        }
        c2h4A0V.A00(c1gbA0P);
        int i = this.A00;
        if (i != 1) {
            if (i == 2) {
                if (immutableList.isEmpty()) {
                    fbUserSession = this.A02;
                    C26917Clg c26917Clg = this.A06;
                    C18O.A1L(fbUserSession, 1, c26917Clg);
                    C24242Bcd c24242Bcd = new C24242Bcd();
                    c24242Bcd.A00 = fbUserSession;
                    c24242Bcd.A02 = migColorScheme;
                    c24242Bcd.A01 = c26917Clg;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c32014Exa = c24242Bcd;
                } else {
                    C31881Euy c31881EuyA05 = C32014Exa.A05(c2h4A0V.A00);
                    fbUserSession = this.A02;
                    c31881EuyA05.A2R(fbUserSession);
                    c31881EuyA05.A2S(immutableList);
                    c31881EuyA05.A01.A04 = (C52082Sn) c2jgA00.A00();
                    c31881EuyA05.A0Y(1.0f);
                    C32014Exa c32014ExaA2N = c31881EuyA05.A2N();
                    C24750yX.A0F(c32014ExaA2N);
                    c32014Exa = c32014ExaA2N;
                }
                c2h4A0V.A00(c32014Exa);
                Emoji emoji = this.A09;
                CharSequence charSequence = this.A0B;
                WeakReference weakReference = this.A0C;
                EA9 ea9 = this.A05;
                C52082Sn c52082Sn = (C52082Sn) c2jgA00.A00();
                C0X0 c0x0 = this.A01;
                C57162hE c57162hE = this.A03;
                C41681s6 c41681s62 = c2h4A0V.A00;
                C25488BxQ c25488BxQ = new C25488BxQ();
                C24041BYo c24041BYo = new C24041BYo(c25488BxQ, c41681s62, 0, 0);
                c24041BYo.A03 = new String[]{"colorScheme", DexStore.CONFIG_FILENAME, "fbUserSession", "fragmentManager", "isSingleLine", "listener", "rootViewRef"};
                BitSet bitSetA1D = AbstractC93734aB.A1D(7);
                c24041BYo.A02 = bitSetA1D;
                c24041BYo.A01 = c25488BxQ;
                c24041BYo.A00 = c41681s62;
                bitSetA1D.clear();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c25488BxQ.A01 = fbUserSession;
                bitSetA1D.set(2);
                c24041BYo.A0L();
                c25488BxQ.A09 = migColorScheme;
                bitSetA1D.set(0);
                EnumC34131dQ enumC34131dQ = EnumC34131dQ.A3D;
                String strA08 = AbstractC480029j.A08(c2h4A0V, 2132025024);
                String strA082 = AbstractC480029j.A08(c2h4A0V, 2132025036);
                List listA1H = AbstractC16250gj.A1H(new DET(c57162hE, c2h4A0V), new InputFilter.LengthFilter(50));
                EnumC34131dQ enumC34131dQ2 = EnumC34131dQ.A0l;
                String strA083 = AbstractC480029j.A08(c2h4A0V, 2132025040);
                C27140CpW c27140CpW = new C27140CpW(fbUserSession, interfaceC77103i2A0x);
                EnumC45781zm enumC45781zm = EnumC45781zm.A02;
                C23899BQc c23899BQc = new C23899BQc();
                c23899BQc.A02 = enumC34131dQ;
                c23899BQc.A06 = emoji;
                c23899BQc.A08 = strA08;
                c23899BQc.A09 = strA082;
                c23899BQc.A07 = charSequence;
                c23899BQc.A0B = listA1H;
                c23899BQc.A01 = 49153;
                c23899BQc.A00 = 6;
                c23899BQc.A03 = enumC34131dQ2;
                c23899BQc.A0A = strA083;
                c23899BQc.A05 = c27140CpW;
                c23899BQc.A04 = enumC45781zm;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C25488BxQ c25488BxQ2 = c24041BYo.A01;
                c25488BxQ2.A07 = c23899BQc;
                BitSet bitSet = c24041BYo.A02;
                bitSet.set(1);
                c25488BxQ2.A0A = weakReference;
                bitSet.set(6);
                c25488BxQ2.A00 = c0x0;
                bitSet.set(3);
                c25488BxQ2.A08 = new DM9(c52082Sn, ea9, size);
                bitSet.set(5);
                c24041BYo.A1m(c57162hE);
                bitSet.set(4);
                c1gbA0H = c24041BYo.A2N();
                C24750yX.A0C(c1gbA0H);
            }
            return C2H5.A0F(c41681s6, c2h4A0V, c29xA00);
        }
        C29X c29xA002 = C61672qw.A00(null, C0RG.A01, 1.0f, 1);
        C41681s6 c41681s63 = c2h4A0V.A00;
        c1gbA0H = AbstractC22363AkO.A0H(c41681s63, AbstractC165627oS.A0V(c41681s63), c29xA002);
        c2h4A0V.A00(c1gbA0H);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA00);
    }
}

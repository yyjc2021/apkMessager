package p000X;

import android.content.Context;
import com.facebook.games.nativetos.kcomponents.GamingLoginNativeToSComponent;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.DIe */
/* loaded from: classes6.dex */
public final class C28007DIe implements E7A {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ C27614Cyd A01;
    public final /* synthetic */ C45907LmD A02;
    public final /* synthetic */ GamingLoginNativeToSComponent A03;
    public final /* synthetic */ C2JG A04;
    public final /* synthetic */ C2JG A05;

    public C28007DIe(Context context, C27614Cyd c27614Cyd, C45907LmD c45907LmD, GamingLoginNativeToSComponent gamingLoginNativeToSComponent, C2JG c2jg, C2JG c2jg2) {
        this.A01 = c27614Cyd;
        this.A04 = c2jg;
        this.A00 = context;
        this.A02 = c45907LmD;
        this.A03 = gamingLoginNativeToSComponent;
        this.A05 = c2jg2;
    }

    @Override // p000X.E7A
    public void DJM(String str, String str2, String str3, List list) {
        EnumC46568MFv enumC46568MFvValueOf = EnumC46568MFv.valueOf(str3 != null ? AbstractC93754aD.A0t(str3) : EnumC46568MFv.A04.toString());
        C27614Cyd c27614Cyd = this.A01;
        C24750yX.A0G(enumC46568MFvValueOf, 3);
        c27614Cyd.A09 = list;
        c27614Cyd.A02 = str2;
        c27614Cyd.A06 = AbstractC27657CzS.A01(str);
        c27614Cyd.A01 = enumC46568MFvValueOf;
        C2JG c2jg = this.A04;
        D47 d47 = D47.A00;
        Context context = this.A00;
        C45907LmD c45907LmD = this.A02;
        C23416B7l c23416B7lA0w = c45907LmD.A0w();
        String strA0l = c23416B7lA0w != null ? c23416B7lA0w.A0l() : null;
        List listA01 = c27614Cyd.A01();
        String strA00 = c27614Cyd.A00();
        HashMap mapA09 = GamingLoginNativeToSComponent.A09(context);
        ImmutableList immutableListA0x = AbstractC165607oQ.A0x(c45907LmD, C23417B7m.class, 264021329, -902094517);
        ArrayList arrayListA1S = AnonymousClass177.A1S(immutableListA0x);
        Iterator<E> it = immutableListA0x.iterator();
        while (it.hasNext()) {
            HT4 ht4A0V = AbstractC93734aB.A0V(it);
            AbstractC22356AkH.A1V(ht4A0V.A0t(106079), ht4A0V.A0r(), arrayListA1S);
        }
        Map mapA08 = C05A.A08(arrayListA1S);
        ImmutableList immutableListA0x2 = AbstractC165607oQ.A0x(c45907LmD, C23415B7k.class, -503707392, 1030261603);
        ArrayList arrayListA1S2 = AnonymousClass177.A1S(immutableListA0x2);
        Iterator<E> it2 = immutableListA0x2.iterator();
        while (it2.hasNext()) {
            HT4 ht4A0V2 = AbstractC93734aB.A0V(it2);
            AbstractC22356AkH.A1V(ht4A0V2.A0t(106079), ht4A0V2.A0r(), arrayListA1S2);
        }
        c2jg.A03(d47.A00(context, enumC46568MFvValueOf, strA0l, strA00, listA01, mapA09, mapA08, C05A.A08(arrayListA1S2)));
        this.A05.A03(enumC46568MFvValueOf);
    }
}

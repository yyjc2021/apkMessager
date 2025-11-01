package p000X;

import com.facebook.common.connectionstatus.FbDataConnectionManager;
import java.util.List;
import java.util.Locale;

/* renamed from: X.2wi */
/* loaded from: classes2.dex */
public final class C64852wi implements C4C5, C4M0 {
    public EnumC57652i8 A00;
    public C49182Eu A01;
    public C49182Eu A02;
    public C49182Eu A03;
    public C49182Eu A04;
    public String A05;
    public String A06;
    public final FbDataConnectionManager A07;
    public final C273418w A08 = C273518x.A00(65824);

    public C64852wi() {
        C57662i9 c57662i9 = (C57662i9) C272118f.A01(16832);
        C57672iA c57672iA = (C57672iA) C272118f.A01(65827);
        FbDataConnectionManager fbDataConnectionManager = (FbDataConnectionManager) C272118f.A01(16831);
        this.A07 = fbDataConnectionManager;
        List list = c57662i9.A04;
        synchronized (list) {
            list.add(this);
        }
        String strName = ((EnumC57652i8) c57662i9.A05.get()).name();
        Locale locale = Locale.ROOT;
        String lowerCase = strName.toLowerCase(locale);
        C24750yX.A0C(lowerCase);
        this.A02 = new C49182Eu(lowerCase);
        c57672iA.A04.add(this);
        Object obj = c57672iA.A05.get();
        C24750yX.A0C(obj);
        String lowerCase2 = ((EnumC57652i8) obj).name().toLowerCase(locale);
        C24750yX.A0C(lowerCase2);
        this.A04 = new C49182Eu(lowerCase2);
        EnumC57652i8 enumC57652i8A06 = fbDataConnectionManager.A06();
        this.A00 = enumC57652i8A06;
        String lowerCase3 = enumC57652i8A06.name().toLowerCase(locale);
        C24750yX.A0C(lowerCase3);
        this.A03 = new C49182Eu(lowerCase3);
    }

    @Override // p000X.C4M0
    public void Br4(EnumC57652i8 enumC57652i8) {
        C24750yX.A0G(enumC57652i8, 0);
        this.A02 = new C49182Eu(C24750yX.A04(enumC57652i8.name()));
    }

    @Override // p000X.C4C5
    public void CBP(EnumC57652i8 enumC57652i8) {
        C24750yX.A0G(enumC57652i8, 0);
        this.A04 = new C49182Eu(C24750yX.A04(enumC57652i8.name()));
    }
}

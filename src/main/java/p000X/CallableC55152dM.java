package p000X;

import java.nio.ByteBuffer;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.concurrent.Callable;

/* renamed from: X.2dM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class CallableC55152dM implements C4LW, Callable {
    public final C55112dI A04;
    public final Locale A05;
    public final C0M4 A00 = new C271918d(16405);
    public final C0M4 A02 = new C271818c(68434);
    public final C0M4 A03 = new C271818c(66013);
    public final C0M4 A01 = new C271818c(65711);

    public CallableC55152dM(C55112dI c55112dI, Locale locale) {
        this.A05 = locale;
        this.A04 = c55112dI;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [X.2dR] */
    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        try {
            C55112dI c55112dI = this.A04;
            Locale locale = this.A05;
            C0M4 c0m4 = c55112dI.A00;
            final ByteBuffer byteBufferA01 = ((C4DS) c0m4.get()).A01(locale);
            AnonymousClass066.A00(byteBufferA01);
            ((InterfaceC16420iF) this.A03.get()).markerPoint("LanguagePackLoader:startParse");
            ((C1FM) c55112dI.A01.get()).A01("DownloadableLanguagePackLoaderDelegate:onParseStart");
            ((C55122dJ) ((C4DS) c0m4.get())).A00.A00.get();
            String str = C0RG.A00.equals(C0RG.A01) ? "android" : "fbt";
            C55192dQ c55192dQ = (C55192dQ) this.A02.get();
            C4DJ c4dj = (C4DJ) this.A01.get();
            C24750yX.A0G(byteBufferA01, 0);
            C24750yX.A0G(c4dj, 2);
            ((C1FM) c55192dQ.A00.A00.get()).A01("FbtLanguagePackParser:StartFlatBufferLanguagePack");
            final String strA01 = ((C1D3) C272118f.A01(16469)).A01();
            ?? r2 = new Object(strA01, byteBufferA01) { // from class: X.2dR
                public final C55212dS A00;
                public final Locale A01;

                {
                    List listA0p;
                    this.A00 = new C55212dS(strA01, byteBufferA01);
                    List listA04 = new C03L("_").A04(strA01, 0);
                    if (listA04.isEmpty()) {
                        listA0p = C17700kr.A00;
                    } else {
                        ListIterator listIterator = listA04.listIterator(listA04.size());
                        while (listIterator.hasPrevious()) {
                            if (((String) listIterator.previous()).length() != 0) {
                                listA0p = AbstractC12100Xa.A0p(listA04, listIterator.nextIndex() + 1);
                                break;
                            }
                        }
                        listA0p = C17700kr.A00;
                    }
                    String[] strArr = (String[]) listA0p.toArray(new String[0]);
                    this.A01 = new Locale(strArr[0], strArr.length > 1 ? strArr[1] : "");
                }
            };
            return new C1Fa(r2, new C1GR(new C55242dV(r2, byteBufferA01), c4dj, str));
        } catch (Throwable th) {
            C55112dI c55112dI2 = this.A04;
            C18960nH.A0E(C55112dI.A02, "onParseFailure() called");
            ((C1FM) c55112dI2.A01.get()).A01("DownloadableLanguagePackLoaderDelegate:onParseFailure");
            throw th;
        }
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        C55112dI c55112dI = this.A04;
        C18960nH.A0E(C55112dI.A02, "onFailure() called");
        C273418w.A0G(((C55122dJ) ((C4DS) c55112dI.A00.get())).A00);
        ((C1FM) c55112dI.A01.get()).A01("DownloadableLanguagePackLoaderDelegate:onFailure");
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        ((C1FM) this.A04.A01.get()).A01("DownloadableLanguagePackLoaderDelegate:onParseDone");
    }
}

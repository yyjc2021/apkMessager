package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.generativeai.suggestions.model.GeneratedStickerSuggestion;
import com.google.common.collect.ImmutableList;
import com.google.gson.Gson;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Br4, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25137Br4 extends C1H4 {
    public FbUserSession A00;
    public C2O6 A01;
    public ThreadKey A02;
    public MigColorScheme A03;
    public InterfaceC22548AnS A04;
    public InterfaceC30112E8y A05;
    public BSS A06;
    public C27615Cyf A07;
    public C27070CoN A08;
    public String A09;
    public Function0 A0A;
    public Function1 A0B;
    public Function2 A0C;
    public Function2 A0D;
    public boolean A0E;

    /* JADX WARN: Removed duplicated region for block: B:16:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final C24827Bm4 A05(C57162hE c57162hE) {
        int iCsH;
        boolean z;
        InterfaceC22548AnS interfaceC22548AnS = this.A04;
        C27615Cyf c27615Cyf = this.A07;
        if (!((C146606sq) C273418w.A0D(c27615Cyf.A01)).A04(this.A02) || C18N.A1X(C146606sq.A00((C146606sq) C273418w.A0D(c27615Cyf.A01)), 36325175532214462L)) {
            iCsH = interfaceC22548AnS.CsH(C0RG.A0u);
        } else {
            MigColorScheme migColorScheme = this.A03;
            C2O6 c2o6 = this.A01;
            if (c2o6 == null) {
                throw AnonymousClass001.A0O();
            }
            iCsH = migColorScheme.CsG(c2o6);
        }
        Function2 function2 = this.A0D;
        int i = ((C146606sq) C273418w.A0D(c27615Cyf.A01)).A02() ? 2132018329 : 2132018328;
        BSS bss = this.A06;
        boolean z2 = bss.A04;
        boolean z3 = bss.A02;
        boolean z4 = bss.A05;
        Function0 function0 = this.A0A;
        C22433AlX c22433AlXA0v = AbstractC22352AkD.A0v(c27615Cyf, 73);
        if (c27615Cyf.A0A) {
            z = ((C146606sq) C273418w.A0D(c27615Cyf.A01)).A02() ? false : true;
        }
        String str = this.A09;
        Boolean boolValueOf = Boolean.valueOf(z);
        C18P.A1J(interfaceC22548AnS, function2);
        AbstractC165617oR.A1V(c57162hE, 6, function0);
        C24827Bm4 c24827Bm4 = new C24827Bm4();
        c24827Bm4.A03 = interfaceC22548AnS;
        c24827Bm4.A00 = iCsH;
        c24827Bm4.A08 = function2;
        c24827Bm4.A07 = c22433AlXA0v;
        c24827Bm4.A01 = i;
        c24827Bm4.A02 = c57162hE;
        c24827Bm4.A04 = boolValueOf;
        c24827Bm4.A0A = z2;
        c24827Bm4.A09 = z3;
        c24827Bm4.A0B = z4;
        c24827Bm4.A06 = function0;
        c24827Bm4.A05 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24827Bm4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:62:0x022e  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        C1GB c25073Bq2;
        ArrayList arrayListA1R;
        C25223Bsa c25223Bsa;
        List list;
        C57162hE c57162hE = (C57162hE) C2J4.A00(c479229a, C29613DvU.A00, AbstractC22352AkD.A1b(c479229a));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C27615Cyf c27615Cyf = this.A07;
        if (((C146606sq) C273418w.A0D(c27615Cyf.A01)).A04(this.A02)) {
            C273418w.A0D(c27615Cyf.A01);
            C1BN.A0A();
            String strA08 = C18N.A1X(C1CO.A03(), 72343617385211985L) ? AbstractC480029j.A08(c2h4A0V, 2132023182) : null;
            C273418w.A0D(c27615Cyf.A01);
            C1BN.A0A();
            String strA082 = C18N.A1X(C1CO.A03(), 72343617385211985L) ? null : AbstractC480029j.A08(c2h4A0V, 2132023160);
            InterfaceC22548AnS interfaceC22548AnS = this.A04;
            int iA04 = AbstractC22355AkG.A0F().A04(EnumC34131dQ.A0h);
            Function1 function1 = this.A0B;
            C50202Iy c50202Iy = C50202Iy.A01;
            C24750yX.A0C(c50202Iy);
            Context contextA09 = AbstractC22353AkE.A09(c2h4A0V);
            FbUserSession fbUserSession = this.A00;
            C24750yX.A0G(fbUserSession, 0);
            Drawable drawableA04 = c50202Iy.A04(contextA09, fbUserSession, C2J0.A0B);
            C2O6 c2o6 = this.A01;
            c25073Bq2 = new C25073Bq2(drawableA04, null, interfaceC22548AnS, c2o6 != null ? Integer.valueOf(this.A03.CsG(c2o6)) : null, strA08, strA082, function1, iA04);
        } else {
            InterfaceC22548AnS interfaceC22548AnS2 = this.A04;
            Function1 function12 = this.A0B;
            C18P.A1I(interfaceC22548AnS2, function12);
            C24161BbK c24161BbK = new C24161BbK();
            c24161BbK.A00 = interfaceC22548AnS2;
            c24161BbK.A01 = function12;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c25073Bq2 = c24161BbK;
        }
        c2h4A0V.A00(c25073Bq2);
        boolean z = this.A0E;
        if (!z) {
            c2h4A0V.A00(A05(c57162hE));
        }
        BSS bss = this.A06;
        if (bss.A03) {
            C27615Cyf c27615Cyf2 = this.A07;
            Gson gson = new Gson();
            Type type = new C39342InP().type;
            C146606sq c146606sq = (C146606sq) C273418w.A0D(c27615Cyf2.A01);
            try {
                list = (List) gson.A07(C18N.A1X(C146606sq.A00(c146606sq), 36319566307737024L) ? C18O.A0k(C146606sq.A00(c146606sq), 36882516261012861L) : "", type);
            } catch (C79503mi e) {
                C18960nH.A0H("GeneratedStickersSearchFragment", "Failed to parse suggested prompt json file", e);
            }
            if (list != null) {
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                for (Object obj : list) {
                    GeneratedStickerSuggestion generatedStickerSuggestion = (GeneratedStickerSuggestion) obj;
                    if (generatedStickerSuggestion.uri.length() != 0 && !((C139276fd) C273418w.A0D(c27615Cyf2.A02)).A0B(C0C4.A04(generatedStickerSuggestion.uri))) {
                        arrayListA0t.add(obj);
                    }
                }
                List listA1N = AbstractC16950jO.A1N(arrayListA0t);
                if (listA1N == null || listA1N.isEmpty() || !((C146606sq) C273418w.A0D(c27615Cyf2.A01)).A02()) {
                    InterfaceC22548AnS interfaceC22548AnS3 = this.A04;
                    C24750yX.A0G(interfaceC22548AnS3, 1);
                    C24094BaF c24094BaF = new C24094BaF();
                    c24094BaF.A00 = interfaceC22548AnS3;
                    c25223Bsa = c24094BaF;
                } else {
                    InterfaceC22548AnS interfaceC22548AnS4 = this.A04;
                    C28447Das c28447Das = new C28447Das(c479229a, c57162hE, this);
                    Handler handlerA09 = AnonymousClass001.A09();
                    C24750yX.A0G(interfaceC22548AnS4, 1);
                    C9OK c9ok = new C9OK();
                    c9ok.A03 = interfaceC22548AnS4;
                    c9ok.A05 = listA1N;
                    c9ok.A01 = handlerA09;
                    c9ok.A04 = c28447Das;
                    c9ok.A07 = false;
                    c9ok.A02 = null;
                    c9ok.A06 = false;
                    c9ok.A00 = 0;
                    c25223Bsa = c9ok;
                }
            }
        } else {
            boolean z2 = bss.A04;
            InterfaceC30112E8y interfaceC30112E8y = this.A05;
            InterfaceC22548AnS interfaceC22548AnS5 = this.A04;
            C27070CoN c27070CoN = this.A08;
            Function2 function2 = this.A0C;
            C27615Cyf c27615Cyf3 = this.A07;
            C4If c4If = c27615Cyf3.A03;
            Function0 function0 = this.A0A;
            boolean zA02 = ((C146606sq) C273418w.A0D(c27615Cyf3.A01)).A02();
            BSS bss2 = this.A06;
            List list2 = bss2.A01;
            ImmutableList immutableList = bss2.A00;
            if (immutableList != null) {
                arrayListA1R = AnonymousClass177.A1R(immutableList);
                Iterator<E> it = immutableList.iterator();
                while (it.hasNext()) {
                    AnonymousClass001.A1J(arrayListA1R, AbstractC22357AkI.A04(AbstractC22353AkE.A12(it)));
                }
            } else {
                arrayListA1R = null;
            }
            C120855mo c120855mo = c27615Cyf3.A04;
            long j = C25223Bsa.A0E;
            C18P.A1J(interfaceC30112E8y, c4If);
            AbstractC93764aE.A14(interfaceC22548AnS5, c27070CoN, function0);
            AbstractC165617oR.A1W(function2, 8, list2);
            C24750yX.A0G(c120855mo, 14);
            C25223Bsa c25223Bsa2 = new C25223Bsa();
            c25223Bsa2.A05 = interfaceC30112E8y;
            c25223Bsa2.A0C = z2;
            c25223Bsa2.A02 = c4If;
            c25223Bsa2.A07 = "generated_suggested_sticker_search_fragment_loader_key";
            c25223Bsa2.A04 = interfaceC22548AnS5;
            c25223Bsa2.A06 = c27070CoN;
            c25223Bsa2.A0A = function0;
            c25223Bsa2.A0B = function2;
            c25223Bsa2.A00 = -7829368;
            c25223Bsa2.A01 = -16776961;
            c25223Bsa2.A0D = zA02;
            c25223Bsa2.A09 = list2;
            c25223Bsa2.A08 = arrayListA1R;
            c25223Bsa2.A03 = c120855mo;
            c25223Bsa = c25223Bsa2;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(c25223Bsa);
        if (z) {
            C2GO c2goA00 = C2GL.A00(c2h4A0V.A00);
            c2goA00.A2P(A05(c57162hE));
            c2goA00.A0L();
            c2h4A0V.A00(c2goA00.A2N());
        }
        return C2H5.A03(c41681s6, c2h4A0V);
    }
}

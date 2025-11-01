package p000X;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import java.lang.ref.WeakReference;
import java.util.concurrent.ExecutorService;
import redex.C$StoreFenceHelper;

/* renamed from: X.GFd */
/* loaded from: classes7.dex */
public final class C34259GFd {
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C30415EMd A00(Context context, FbUserSession fbUserSession, GLC glc) {
        boolean z;
        C30415EMd c30415EMd = new C30415EMd();
        c30415EMd.A05 = C271818c.A00(16424);
        c30415EMd.A0Q = (ExecutorService) C272118f.A01(16423);
        C271818c c271818cA00 = C271818c.A00(66086);
        c30415EMd.A07 = c271818cA00;
        c30415EMd.A09 = C271818c.A00(99221);
        GUY guy = new GUY(c30415EMd, 0);
        c30415EMd.A02 = guy;
        C30421EMj c30421EMj = new C30421EMj();
        c30421EMj.A00 = AbstractC93734aB.A1C(c30415EMd);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c30415EMd.A0E = c30421EMj;
        c30415EMd.A0L = new Object();
        c30415EMd.A00 = -1;
        c30415EMd.A0F = new G8Y();
        c30415EMd.A0V = false;
        c30415EMd.A0M = "";
        c30415EMd.A04 = fbUserSession;
        AbstractC272018e.A07(context, 164281);
        C0Js c0Js = (C0Js) C272118f.A01(65750);
        C4MP c4mp = (C4MP) AbstractC272018e.A07(context, 483);
        AbstractC272018e.A07(context, 164283);
        AbstractC272018e.A07(context, 164282);
        EM9 em9 = (EM9) C1C7.A02(context, fbUserSession, 100458);
        c30415EMd.A0G = em9;
        c30415EMd.A06 = AbstractC22352AkD.A0J(context, 99197);
        c30415EMd.A08 = ECF.A0J(fbUserSession, 99219);
        String str = glc.A0B;
        c30415EMd.A0O = str;
        c30415EMd.A0A = new G11(c0Js);
        if ("universal_search".equals(str)) {
            c271818cA00.get();
            z = C18N.A1X(AbstractC93734aB.A0o(fbUserSession, 0), 72341976707768391L);
        }
        WeakReference weakReferenceA1C = AbstractC93734aB.A1C(guy);
        long j = glc.A00;
        C271818c c271818cA002 = C271818c.A00(16458);
        GD3 gd3 = new GD3();
        gd3.A01 = new GUY(gd3, 1);
        gd3.A05 = new Object();
        gd3.A04 = em9;
        gd3.A06 = str;
        gd3.A07 = weakReferenceA1C;
        gd3.A00 = j;
        gd3.A08 = em9.A02();
        gd3.A03 = c271818cA002;
        gd3.A09 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c30415EMd.A0C = gd3;
        ImmutableList.Builder builder = glc.A06;
        c30415EMd.A0H = builder.build();
        c30415EMd.A0I = builder.build();
        c30415EMd.A03 = ECF.A0E(c30415EMd.A0H.size());
        c30415EMd.A0J = glc.A07.build();
        ImmutableList immutableListBuild = glc.A08.build();
        HNZ hnz = glc.A05;
        AbstractC272018e.A0F(c4mp);
        try {
            C32752Fat c32752Fat = new C32752Fat();
            c32752Fat.A00 = C271818c.A00(16424);
            c32752Fat.A02 = (EM9) C1C7.A04(fbUserSession, 100458);
            c32752Fat.A04 = str;
            c32752Fat.A03 = immutableListBuild;
            c32752Fat.A01 = hnz;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            c30415EMd.A0B = c32752Fat;
            ImmutableList.Builder builder2 = ImmutableList.builder();
            ImmutableList immutableListBuild2 = glc.A0A.build();
            for (int i = 0; i < immutableListBuild2.size(); i++) {
                String str2 = c30415EMd.A0O;
                String strA0V = AbstractC10760Rg.A0V("RendererHelper", i);
                HQD hqd = (HQD) immutableListBuild2.get(i);
                EMY emy = new EMY();
                emy.A03 = C271818c.A00(16424);
                emy.A04 = C271818c.A00(66086);
                Looper looper = (Looper) AbstractC272018e.A07(context, 16402);
                C0Js c0Js2 = (C0Js) C272118f.A01(65750);
                emy.A08 = str2;
                emy.A07 = strA0V;
                emy.A06 = hqd;
                emy.A05 = new G11(c0Js2);
                emy.A01 = new Handler(looper, new GUY(emy, 3));
                emy.A02 = fbUserSession;
                emy.A00 = context;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                builder2.add((Object) emy);
            }
            c30415EMd.A0K = builder2.build();
            String str3 = c30415EMd.A0O;
            ImmutableList immutableListBuild3 = glc.A09.build();
            C32932FfN c32932FfN = new C32932FfN();
            GUY guy2 = new GUY(c32932FfN, 2);
            c32932FfN.A01 = guy2;
            Looper looper2 = (Looper) AbstractC272018e.A07(context, 16402);
            c32932FfN.A05 = str3;
            c32932FfN.A02 = new Handler(looper2, guy2);
            c32932FfN.A04 = immutableListBuild3;
            c32932FfN.A03 = fbUserSession;
            c32932FfN.A00 = context;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c30415EMd.A0D = c32932FfN;
            c30415EMd.A0T = glc.A03;
            c30415EMd.A0S = glc.A02;
            c30415EMd.A01 = glc.A01;
            c30415EMd.A0U = glc.A04;
            C4GG it = c30415EMd.A0H.iterator();
            while (it.hasNext()) {
                InterfaceC36393HQs interfaceC36393HQs = (InterfaceC36393HQs) it.next();
                interfaceC36393HQs.A5S(c30415EMd.A0E);
                c30415EMd.A03.put(interfaceC36393HQs, EMV.A05);
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c30415EMd;
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }
}

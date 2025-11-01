package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.GQk */
/* loaded from: classes7.dex */
public final class C34418GQk {
    public static final Function1 A0F = C36225HKb.A00;
    public static final Function1 A0G = C36226HKc.A00;
    public C30415EMd A00;
    public Integer A01;
    public boolean A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final HNO A07;
    public final GKR A08;
    public final Context A09;
    public final FbUserSession A0A;
    public final C2B8 A0B;
    public final HNW A0C;
    public final AbstractC35348GqV A0D;
    public final String A0E;

    public C34418GQk(Context context, FbUserSession fbUserSession, C2B8 c2b8, String str) {
        C18P.A1J(c2b8, fbUserSession);
        this.A0B = c2b8;
        this.A09 = context;
        this.A0A = fbUserSession;
        this.A0E = str;
        this.A07 = new GoZ(this);
        this.A0D = new F3M(this, 2);
        this.A0C = new C35309Gpr(this, 2);
        this.A06 = C273318u.A01(context, 101073);
        this.A03 = AbstractC22354AkF.A0A();
        this.A04 = C273318u.A01(context, 99205);
        this.A05 = C273318u.A01(context, 99207);
        C273418w.A0G(C273318u.A01(context, 99206));
        this.A08 = new GKR(fbUserSession, context);
        this.A01 = C0RG.A00;
        this.A00 = A00();
    }

    private final C30415EMd A00() {
        InterfaceC36393HQs interfaceC36393HQsA00;
        ClientDataSourceIdentifier clientDataSourceIdentifier;
        Fx9 fx9 = (Fx9) C273418w.A0D(this.A04);
        Integer num = this.A01;
        C2B8 c2b8 = this.A0B;
        AbstractC35348GqV abstractC35348GqV = this.A0D;
        HNW hnw = this.A0C;
        Context context = this.A09;
        FbUserSession fbUserSession = this.A0A;
        AbstractC93764aE.A0j(0, num, abstractC35348GqV, hnw);
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        C0M4 c0m4 = fx9.A00.A00;
        if (((C41321rL) c0m4.get()).A0H(fbUserSession)) {
            if (((C41321rL) c0m4.get()).A03()) {
                AbstractC272018e.A05(164214);
                interfaceC36393HQsA00 = new C35324Gq6(fbUserSession, context);
                clientDataSourceIdentifier = ClientDataSourceIdentifier.A0U;
            } else {
                if (c2b8 == C2B8.A0L || c2b8 == C2B8.A0I) {
                    C35313Gpv c35313Gpv = new C35313Gpv();
                    c35313Gpv.A00 = context;
                    c35313Gpv.A01 = fbUserSession;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    linkedHashMapA10.put(c35313Gpv, ClientDataSourceIdentifier.A0t);
                }
                AbstractC272018e.A05(164215);
                interfaceC36393HQsA00 = C34266GFl.A00(context, fbUserSession, c2b8);
                clientDataSourceIdentifier = ClientDataSourceIdentifier.A0c;
            }
            linkedHashMapA10.put(interfaceC36393HQsA00, clientDataSourceIdentifier);
        }
        GLC glc = new GLC((C35346GqT) AbstractC272018e.A05(99208), "omnipicker_nullstate_suggestions");
        glc.A02(linkedHashMapA10.keySet());
        glc.A01(abstractC35348GqV);
        glc.A09.add((Object) hnw);
        glc.A01 = -1L;
        ((GAH) C272118f.A01(99165)).A00(fbUserSession, null, c2b8, glc, linkedHashMapA10);
        AbstractC272018e.A05(99232);
        return C34259GFd.A00(context, fbUserSession, glc);
    }

    public void A01(FbUserSession fbUserSession, HNN hnn) {
        C24750yX.A0G(fbUserSession, 1);
        GRa gRa = (GRa) C273418w.A0D(this.A05);
        Context context = this.A09;
        C2B8 c2b8 = this.A0B;
        String str = this.A0E;
        gRa.A00 = context;
        gRa.A08 = c2b8;
        ECF.A1Q(gRa.A02, 99206);
        GKR gkr = new GKR(fbUserSession, context);
        gRa.A07 = gkr;
        gkr.A01 = c2b8;
        gkr.A00 = hnn;
        gRa.A01 = fbUserSession;
        gRa.A0D = str;
        GKR gkr2 = this.A08;
        gkr2.A01 = c2b8;
        gkr2.A00 = hnn;
    }

    public void A02(ImmutableList immutableList) {
        C24750yX.A0G(immutableList, 0);
        ((GRa) C273418w.A0D(this.A05)).A09 = immutableList;
    }

    public void A03(ImmutableList immutableList, CharSequence charSequence) {
        C24750yX.A0G(immutableList, 0);
        if (charSequence == null || AbstractC18130li.A0Q(charSequence)) {
            GRa gRa = (GRa) C273418w.A0D(this.A05);
            if (gRa.A0K) {
                gRa.A0K = false;
                GRa.A00(gRa).A00(C18N.A0c(), "");
            }
            Function1 function1 = A0G;
            ArrayList arrayListA1R = AnonymousClass177.A1R(immutableList);
            Iterator<E> it = immutableList.iterator();
            while (it.hasNext()) {
                arrayListA1R.add(function1.invoke(it.next()));
            }
            C273418w.A0E(this.A03).execute(new RunnableC36038HCg(this, C18N.A0d(arrayListA1R)));
            return;
        }
        Function1 function12 = A0F;
        ArrayList arrayListA1S = AnonymousClass177.A1S(immutableList);
        Iterator<E> it2 = immutableList.iterator();
        while (it2.hasNext()) {
            arrayListA1S.add(function12.invoke(it2.next()));
        }
        ImmutableList immutableListA0d = C18N.A0d(arrayListA1S);
        C0M4 c0m4 = this.A05.A00;
        GRa gRa2 = (GRa) c0m4.get();
        immutableListA0d.isEmpty();
        gRa2.A0C = charSequence.toString();
        gRa2.A0K = true;
        gRa2.A0A = ImmutableSet.A08(new C36721iF(new H75(10), immutableListA0d));
        GRa.A00(gRa2).A00(immutableListA0d, charSequence.toString());
        this.A02 = ((GRa) c0m4.get()).A0L;
    }

    public void A04(Integer num) {
        C24750yX.A0G(num, 0);
        this.A01 = num;
        ((GRa) C273418w.A0D(this.A05)).A0B = num;
        this.A00 = A00();
    }
}

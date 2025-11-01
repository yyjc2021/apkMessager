package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.mapbox.mapboxsdk.C0424R;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GRS {
    public static final List A0D;
    public static final List A0E;
    public static final List A0F;
    public static final List A0G;
    public static final List A0H;
    public static final List A0I;
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;

    static {
        ClientDataSourceIdentifier clientDataSourceIdentifier = ClientDataSourceIdentifier.A0L;
        ClientDataSourceIdentifier clientDataSourceIdentifier2 = ClientDataSourceIdentifier.A0f;
        ClientDataSourceIdentifier clientDataSourceIdentifier3 = ClientDataSourceIdentifier.A0W;
        ClientDataSourceIdentifier clientDataSourceIdentifier4 = ClientDataSourceIdentifier.A0c;
        ClientDataSourceIdentifier clientDataSourceIdentifier5 = ClientDataSourceIdentifier.A0V;
        ClientDataSourceIdentifier clientDataSourceIdentifier6 = ClientDataSourceIdentifier.A0M;
        ClientDataSourceIdentifier clientDataSourceIdentifier7 = ClientDataSourceIdentifier.A0U;
        A0G = AbstractC16250gj.A1H(clientDataSourceIdentifier, clientDataSourceIdentifier2, clientDataSourceIdentifier3, clientDataSourceIdentifier4, clientDataSourceIdentifier5, clientDataSourceIdentifier6, clientDataSourceIdentifier7);
        A0H = AbstractC16250gj.A1H(clientDataSourceIdentifier2, clientDataSourceIdentifier3, clientDataSourceIdentifier, clientDataSourceIdentifier4, clientDataSourceIdentifier5, clientDataSourceIdentifier6, clientDataSourceIdentifier7);
        A0I = AbstractC16250gj.A1H(clientDataSourceIdentifier2, clientDataSourceIdentifier3, clientDataSourceIdentifier4, clientDataSourceIdentifier, clientDataSourceIdentifier5, clientDataSourceIdentifier6, clientDataSourceIdentifier7);
        A0D = AbstractC16250gj.A1H(clientDataSourceIdentifier, clientDataSourceIdentifier2, clientDataSourceIdentifier4, clientDataSourceIdentifier5, clientDataSourceIdentifier6, clientDataSourceIdentifier7);
        A0F = AbstractC16250gj.A1H(clientDataSourceIdentifier, clientDataSourceIdentifier2, ClientDataSourceIdentifier.A0m, clientDataSourceIdentifier4, clientDataSourceIdentifier5, clientDataSourceIdentifier6, clientDataSourceIdentifier7);
        A0E = AbstractC16250gj.A1H(clientDataSourceIdentifier2, clientDataSourceIdentifier4);
    }

    public GRS(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(fbUserSession, 2);
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A0A = ECG.A0H();
        this.A08 = C273318u.A00(164220);
        this.A04 = C273318u.A00(99232);
        this.A0C = C273318u.A00(164215);
        this.A02 = C273318u.A00(164217);
        this.A03 = C273318u.A00(164216);
        this.A07 = C273318u.A00(164219);
        this.A09 = C273318u.A00(164221);
        this.A06 = C273318u.A00(164218);
        this.A05 = C273318u.A00(164214);
        this.A0B = C273518x.A00(67655);
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C33903Fxs A00(FbUserSession fbUserSession, GLC glc, GRS grs) {
        LinkedHashMap linkedHashMapA10;
        List list;
        C0M4 c0m4 = grs.A0B.A00;
        if (((C34421dv) c0m4.get()).A01() || !C18N.A1X(AbstractC165617oR.A0Q(grs.A0A), 72343308148352853L)) {
            boolean zA01 = ((C34421dv) c0m4.get()).A01();
            linkedHashMapA10 = C18N.A10();
            if (zA01) {
                list = A0E;
            } else {
                C0M4 c0m42 = grs.A0A.A00;
                boolean zA1X = C18N.A1X(C1CO.A04(c0m42), 72343308148221779L);
                C4A5 c4a5A04 = C1CO.A04(c0m42);
                if (zA1X) {
                    int iA08 = C18N.A08(c4a5A04, 72624783125382870L);
                    if (iA08 == 0) {
                        list = A0G;
                    } else if (iA08 == 1) {
                        list = A0H;
                    } else if (iA08 == 2) {
                        list = A0I;
                    }
                } else {
                    list = C18N.A1X(c4a5A04, 72343308148877143L) ? A0F : A0D;
                }
            }
        } else {
            linkedHashMapA10 = C18N.A10();
            list = C17700kr.A00;
        }
        A01(grs, linkedHashMapA10, list);
        glc.A02(linkedHashMapA10.keySet());
        glc.A01 = -1L;
        glc.A03 = false;
        glc.A02 = true;
        glc.A08.add((Object) C30414EMc.A00);
        GAH gah = (GAH) C272118f.A01(99165);
        C2B8 c2b8 = C2B8.A0S;
        Context context = grs.A00;
        gah.A00(fbUserSession, ((C5TV) AbstractC29061Hl.A04(context, fbUserSession, 49281)).A0G, c2b8, glc, linkedHashMapA10);
        C273418w.A0G(grs.A04);
        return new C33903Fxs(C34259GFd.A00(context, fbUserSession, glc));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [X.Gq2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v12, types: [X.Gpx, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v3, types: [X.EEo, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v5, types: [X.EEp] */
    /* JADX WARN: Type inference failed for: r1v6, types: [X.EEn, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v8, types: [X.EFS] */
    /* JADX WARN: Type inference failed for: r1v9, types: [X.Gq6] */
    public static final void A01(GRS grs, LinkedHashMap linkedHashMap, List list) {
        ClientDataSourceIdentifier clientDataSourceIdentifier;
        EFR efr;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ClientDataSourceIdentifier clientDataSourceIdentifier2 = (ClientDataSourceIdentifier) it.next();
            AbstractC33333Fno abstractC33333Fno = AbstractC33333Fno.$redex_init_class;
            switch (clientDataSourceIdentifier2.ordinal()) {
                case 13:
                    C273418w.A0G(grs.A08);
                    Context context = grs.A00;
                    FbUserSession fbUserSession = grs.A01;
                    C2B8 c2b8 = C2B8.A0S;
                    ?? c30241EEo = new C30241EEo();
                    c30241EEo.A00 = context;
                    c30241EEo.A01 = fbUserSession;
                    c30241EEo.A08 = c2b8;
                    C33901Fxq c33901Fxq = new C33901Fxq(c30241EEo);
                    c30241EEo.A0B = c33901Fxq;
                    c30241EEo.A09 = new C30239EEm();
                    C273318u.A05(context, 99295);
                    c30241EEo.A03 = C273318u.A01(context, 99425);
                    G8V g8v = (G8V) C272118f.A01(99162);
                    c30241EEo.A0A = (C32961Fg5) C1C7.A02(context, fbUserSession, 99156);
                    c30241EEo.A07 = new H7M(ClientDataSourceIdentifier.A0f);
                    c30241EEo.A04 = C273318u.A01(context, 99163);
                    C32944Ffe c32944Ffe = (C32944Ffe) C273418w.A0D(C273318u.A01(context, 99170));
                    c32944Ffe.A00(fbUserSession, context);
                    c30241EEo.A06 = c32944Ffe;
                    g8v.A00.A02(AbstractC93734aB.A1C(c33901Fxq));
                    c30241EEo.A02 = C273318u.A01(context, 99197);
                    c30241EEo.A0D = ((C5TV) C1C7.A02(context, fbUserSession, 49281)).A0G.A02;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    clientDataSourceIdentifier = ClientDataSourceIdentifier.A0X;
                    efr = c30241EEo;
                    linkedHashMap.put(efr, clientDataSourceIdentifier);
                    break;
                case 34:
                    C273418w.A0G(grs.A0C);
                    ?? A00 = C34266GFl.A00(grs.A00, grs.A01, C2B8.A0S);
                    clientDataSourceIdentifier = ClientDataSourceIdentifier.A0c;
                    efr = A00;
                    linkedHashMap.put(efr, clientDataSourceIdentifier);
                    break;
                case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                    if (!ECH.A0R(grs.A0A).A06()) {
                        break;
                    } else {
                        C273418w.A0G(grs.A03);
                        ?? A002 = GFk.A00(grs.A00, grs.A01, C2B8.A0S);
                        clientDataSourceIdentifier = ClientDataSourceIdentifier.A0M;
                        efr = A002;
                        linkedHashMap.put(efr, clientDataSourceIdentifier);
                        break;
                    }
                case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                    if (!ECH.A0R(grs.A0A).A06()) {
                        break;
                    } else {
                        C273418w.A0G(grs.A02);
                        Context context2 = grs.A00;
                        FbUserSession fbUserSession2 = grs.A01;
                        C2B8 c2b82 = C2B8.A0S;
                        EFR efr2 = new EFR();
                        efr2.A00 = context2;
                        efr2.A01 = fbUserSession2;
                        efr2.A08 = c2b82;
                        efr2.A06 = ECG.A0H();
                        efr2.A09 = new C30239EEm();
                        efr2.A04 = AbstractC29061Hl.A00(context2, fbUserSession2, 99125);
                        efr2.A02 = C273518x.A00(16431);
                        efr2.A05 = AbstractC29061Hl.A00(context2, fbUserSession2, 99156);
                        efr2.A03 = C273318u.A01(context2, 99197);
                        efr2.A0A = ((C5TV) C1C7.A02(context2, fbUserSession2, 49281)).A0G.A02;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        clientDataSourceIdentifier = ClientDataSourceIdentifier.A0L;
                        efr = efr2;
                        linkedHashMap.put(efr, clientDataSourceIdentifier);
                        break;
                    }
                case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                    C273418w.A0G(grs.A07);
                    Context context3 = grs.A00;
                    FbUserSession fbUserSession3 = grs.A01;
                    ?? c30240EEn = new C30240EEn();
                    c30240EEn.A00 = context3;
                    c30240EEn.A01 = fbUserSession3;
                    c30240EEn.A05 = new C30239EEm();
                    c30240EEn.A02 = C273318u.A01(context3, 99197);
                    c30240EEn.A07 = (C33325Fnf) AbstractC272018e.A07(context3, 99161);
                    c30240EEn.A06 = new GJ5(context3, fbUserSession3, new C35417Grh(c30240EEn), false);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    clientDataSourceIdentifier = ClientDataSourceIdentifier.A0V;
                    efr = c30240EEn;
                    linkedHashMap.put(efr, clientDataSourceIdentifier);
                    break;
                case 51:
                    C41321rL c41321rLA0R = ECH.A0R(grs.A0A);
                    FbUserSession fbUserSession4 = grs.A01;
                    if (!c41321rLA0R.A03()) {
                        break;
                    } else {
                        C273418w.A0G(grs.A05);
                        ?? c35324Gq6 = new C35324Gq6(fbUserSession4, grs.A00);
                        clientDataSourceIdentifier = ClientDataSourceIdentifier.A0U;
                        efr = c35324Gq6;
                        linkedHashMap.put(efr, clientDataSourceIdentifier);
                        break;
                    }
                case 52:
                    C273418w.A0G(grs.A09);
                    Context context4 = grs.A00;
                    FbUserSession fbUserSession5 = grs.A01;
                    ?? c35320Gq2 = new C35320Gq2();
                    c35320Gq2.A00 = context4;
                    c35320Gq2.A01 = fbUserSession5;
                    c35320Gq2.A05 = new C30239EEm();
                    c35320Gq2.A07 = AnonymousClass016.A01(new C22605AoO(c35320Gq2, 1));
                    c35320Gq2.A02 = ECG.A0H();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    clientDataSourceIdentifier = ClientDataSourceIdentifier.A0W;
                    efr = c35320Gq2;
                    linkedHashMap.put(efr, clientDataSourceIdentifier);
                    break;
                case 53:
                    C273418w.A0G(grs.A06);
                    Context context5 = grs.A00;
                    FbUserSession fbUserSession6 = grs.A01;
                    ?? c35315Gpx = new C35315Gpx();
                    c35315Gpx.A00 = context5;
                    c35315Gpx.A01 = fbUserSession6;
                    c35315Gpx.A03 = new C30239EEm();
                    c35315Gpx.A05 = AnonymousClass016.A00(C0RG.A0C, new C22605AoO(c35315Gpx, 0));
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    clientDataSourceIdentifier = ClientDataSourceIdentifier.A0m;
                    efr = c35315Gpx;
                    linkedHashMap.put(efr, clientDataSourceIdentifier);
                    break;
            }
        }
    }
}

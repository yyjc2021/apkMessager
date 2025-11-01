package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.accountswitch.pagereply.PageAccountSwitchActivity;
import com.facebook.messaging.database.threads.MessagesDbContentProvider;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.SingletonImmutableSet;
import com.mapbox.mapboxsdk.C0424R;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class EGU implements InterfaceC12750aj {

    /* renamed from: $t */
    public final int f1657$t;
    public final Object A00;

    public EGU(Context context, int i) {
        this.f1657$t = i;
        switch (i) {
            case 1:
            case 21:
            case 22:
            case 23:
            case 24:
                this.A00 = context;
                break;
            default:
                this.A00 = context;
                break;
        }
    }

    public static EGU A00(Object obj, int i) {
        return new EGU(obj, i);
    }

    @Override // p000X.InterfaceC12750aj
    public /* bridge */ /* synthetic */ Object get() {
        ImmutableList immutableListM411of;
        ImmutableList.Builder builderA0x;
        switch (this.f1657$t) {
            case 0:
                return AbstractC29061Hl.A06(((PageAccountSwitchActivity) this.A00).A0J, 131905);
            case 1:
                return C273318u.A05((Context) this.A00, 98399);
            case 2:
                return ECG.A0q();
            case 3:
                return C1C7.A04(C1BN.A01(), 65744);
            case 4:
                return C1C7.A04(C1BN.A01(), 49392);
            case 5:
                return AbstractC165627oS.A12(((C32804FcJ) this.A00).A00, 101205);
            case 6:
                return AbstractC272018e.A05(66265);
            case 7:
                Context context = (Context) this.A00;
                int i = C56319S0n.A1m;
                return AbstractC272018e.A07(context, 100736);
            case 8:
                return AbstractC272018e.A09(((C32923Feu) this.A00).A00, 66270);
            case 9:
                return C1C7.A04(MessagesDbContentProvider.Impl.A01((MessagesDbContentProvider.Impl) this.A00), 115501);
            case 10:
                return C1C7.A04(MessagesDbContentProvider.Impl.A01((MessagesDbContentProvider.Impl) this.A00), 49596);
            case 11:
                return AbstractC272018e.A06(98344);
            case 12:
                return AbstractC272018e.A05(98658);
            case 13:
                F3V f3v = (F3V) this.A00;
                ImmutableList.Builder builder = ImmutableList.builder();
                Context context2 = f3v.A02;
                AbstractC272018e.A07(context2, 164287);
                C2B8 c2b8 = f3v.A05;
                FbUserSession fbUserSession = f3v.A03;
                builder.add((Object) new C35359Gqg(context2, fbUserSession, c2b8));
                C1F6 c1f6A17 = ECF.A17();
                C273418w.A0G(ECF.A0u(f3v.A04).A01);
                AbstractC272018e.A07(context2, 99168);
                return new C35321Gq3(f3v, ECF.A14(builder, C34261GFf.A00(context2, fbUserSession, c1f6A17.build())));
            case 14:
                C35362Gqj c35362Gqj = (C35362Gqj) this.A00;
                builderA0x = ImmutableList.builder();
                AbstractC272018e.A05(164284);
                Context context3 = c35362Gqj.A00;
                FbUserSession fbUserSession2 = c35362Gqj.A01;
                C35355Gqc c35355Gqc = new C35355Gqc();
                c35355Gqc.A02 = C271818c.A00(67424);
                c35355Gqc.A00 = context3;
                c35355Gqc.A01 = fbUserSession2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                builderA0x.add((Object) c35355Gqc);
                c35362Gqj.A02.get();
                immutableListM411of = builderA0x.build();
                C24750yX.A0G(immutableListM411of, 1);
                return new C35321Gq3(null, immutableListM411of);
            case 15:
                C35360Gqh c35360Gqh = (C35360Gqh) this.A00;
                builderA0x = AbstractC93734aB.A0x();
                C273418w.A0G(c35360Gqh.A02.A01);
                builderA0x.add(C1C7.A04(c35360Gqh.A00, 99172));
                immutableListM411of = builderA0x.build();
                C24750yX.A0G(immutableListM411of, 1);
                return new C35321Gq3(null, immutableListM411of);
            case 16:
                C35358Gqf c35358Gqf = (C35358Gqf) this.A00;
                AbstractC272018e.A05(99168);
                immutableListM411of = ImmutableList.m411of((Object) C34261GFf.A00(FbInjector.A00(), c35358Gqf.A00, new SingletonImmutableSet(EnumC32503FMv.A0D)));
                C24750yX.A0G(immutableListM411of, 1);
                return new C35321Gq3(null, immutableListM411of);
            case 17:
            case 18:
                C35361Gqi c35361Gqi = (C35361Gqi) this.A00;
                ImmutableList.Builder builder2 = ImmutableList.builder();
                Context context4 = c35361Gqi.A00;
                AbstractC272018e.A07(context4, 164285);
                C2B8 c2b82 = c35361Gqi.A05;
                FbUserSession fbUserSession3 = c35361Gqi.A01;
                builder2.add((Object) new F3V(context4, fbUserSession3, c2b82));
                builder2.add((Object) ((HTL) AbstractC272018e.A07(context4, 481)).A0y(fbUserSession3));
                AbstractC272018e.A07(context4, 99196);
                builder2.add((Object) C34262GFg.A00(context4, fbUserSession3, c2b82));
                AbstractC272018e.A07(context4, 164286);
                ImmutableList immutableListA14 = ECF.A14(builder2, new C35358Gqf(fbUserSession3));
                C24750yX.A0G(immutableListA14, 1);
                return new C35321Gq3(null, immutableListA14);
            case 19:
                return AbstractC272018e.A07(((C35347GqU) this.A00).A02, 98344);
            case 20:
                return ((FbUserSessionImpl) C18O.A0C().A02()).A02;
            case 21:
            case 23:
                return AbstractC165627oS.A12((Context) this.A00, 100036);
            case 22:
            case 24:
                return AbstractC165627oS.A12((Context) this.A00, 99967);
            case 25:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return AbstractC93744aC.A0b(66264);
            case 26:
                return C28231Dh.A01(FbInjector.A00(), 16473);
            case 27:
                return AbstractC93744aC.A0b(66270);
            case 28:
                return AbstractC272018e.A05(98331);
            case 29:
                return AbstractC272018e.A05(100563);
            case 30:
                InterfaceC76673fl interfaceC76673fl = ((C34167GAi) this.A00).A00;
                return C1C7.A03(interfaceC76673fl, ECI.A0F(interfaceC76673fl), 65744);
            case 31:
                return AbstractC272018e.A06(66265);
            case 32:
                return ((FbUserSessionImpl) ((FbUserSession) this.A00)).A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return "mib_inbox_launch";
            case 34:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return C272118f.A01(131190);
            case 36:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return AbstractC272018e.A05(65560);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
            default:
                return AbstractC165627oS.A12((Context) AbstractC93744aC.A0f((C1Ae) this.A00, 66026), 99727);
            case 44:
                return AbstractC272018e.A05(98317);
        }
    }

    public EGU(Object obj, int i) {
        this.f1657$t = i;
        this.A00 = obj;
    }
}

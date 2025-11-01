package p000X;

import android.content.Context;
import android.os.Handler;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbui.widget.glyph.GlyphView;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.player.RichVideoPlayer;
import com.facebook.video.plugins.CoverImagePlugin;
import com.facebook.video.plugins.LoadingSpinnerPlugin;
import com.facebook.video.plugins.XappCoverImagePlugin;
import com.facebook.video.plugins.common.VideoPlugin;
import com.facebook.xapp.messaging.video.plugins.statebutton.VideoStateButton;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.Set;
import kotlin.Deprecated;
import redex.C$StoreFenceHelper;

@Deprecated(message = "")
/* renamed from: X.Igg */
/* loaded from: classes8.dex */
public abstract class AbstractC39108Igg extends AbstractC40687JOe {
    public static final Set A0H = new C43290KcK(0);
    public static final Set A0I = new C43290KcK(1);
    public Context A00;
    public C0M4 A01;
    public C0M4 A02;
    public PlayerOrigin A03;
    public ImmutableList A04;
    public ImmutableList A05;
    public ImmutableList A06;
    public ImmutableList A07;
    public ImmutableList A08;
    public ImmutableList A09;
    public ImmutableList A0A;
    public ImmutableList A0B;
    public ImmutableList A0C;
    public InterfaceC12750aj A0D;
    public boolean A0E;
    public final Handler A0F;
    public final C273418w A0G;

    public AbstractC39108Igg(Context context) {
        C24750yX.A0G(context, 1);
        this.A0F = AnonymousClass001.A09();
        this.A0G = C273518x.A00(16833);
        this.A00 = context;
        C273418w c273418wA01 = C273318u.A01(context, 98486);
        this.A01 = C273318u.A00(16425);
        this.A02 = C273518x.A00(114767);
        this.A0D = new C43226KbD(context, 26);
        this.A0E = C273418w.A0K(c273418wA01);
    }

    private ImmutableList A00(EnumC36521HWy enumC36521HWy, boolean z) {
        switch (AbstractC36436HSr.A0D(enumC36521HWy, 1)) {
            case 0:
            case 9:
            case 10:
            case 11:
            case 12:
                return null;
            case 1:
                break;
            case 2:
                ImmutableList immutableList = this.A07;
                if (immutableList != null || !z) {
                    return immutableList;
                }
                ImmutableList.Builder builder = ImmutableList.builder();
                ImmutableList immutableListA05 = this.A0B;
                if (immutableListA05 == null) {
                    immutableListA05 = A05();
                    this.A0B = immutableListA05;
                }
                builder.addAll(immutableListA05);
                ImmutableList immutableListA02 = C1C4.A02(builder, C18N.A0c());
                this.A07 = immutableListA02;
                return immutableListA02;
            case 3:
                ImmutableList immutableList2 = this.A06;
                if (immutableList2 != null || !z) {
                    return immutableList2;
                }
                ImmutableList.Builder builder2 = ImmutableList.builder();
                ImmutableList immutableListA052 = this.A0B;
                if (immutableListA052 == null) {
                    immutableListA052 = A05();
                    this.A0B = immutableListA052;
                }
                builder2.addAll(immutableListA052);
                ImmutableList immutableListA022 = C1C4.A02(builder2, C18N.A0c());
                this.A06 = immutableListA022;
                return immutableListA022;
            case 4:
                ImmutableList immutableList3 = this.A09;
                if (immutableList3 != null || !z) {
                    return immutableList3;
                }
                ImmutableList.Builder builder3 = ImmutableList.builder();
                ImmutableList immutableListA053 = this.A0B;
                if (immutableListA053 == null) {
                    immutableListA053 = A05();
                    this.A0B = immutableListA053;
                }
                builder3.addAll(immutableListA053);
                ImmutableList immutableListA023 = C1C4.A02(builder3, C18N.A0c());
                this.A09 = immutableListA023;
                return immutableListA023;
            case 5:
                ImmutableList immutableList4 = this.A04;
                if (immutableList4 != null) {
                    return immutableList4;
                }
                if (z) {
                    ImmutableList immutableListA024 = C1C4.A02(ImmutableList.builder(), A03());
                    this.A04 = immutableListA024;
                    return immutableListA024;
                }
                break;
            case 6:
                ImmutableList immutableList5 = this.A05;
                if (immutableList5 != null || !z) {
                    return immutableList5;
                }
                ImmutableList.Builder builder4 = ImmutableList.builder();
                ImmutableList immutableListA054 = this.A0B;
                if (immutableListA054 == null) {
                    immutableListA054 = A05();
                    this.A0B = immutableListA054;
                }
                builder4.addAll(immutableListA054);
                ImmutableList immutableListA025 = C1C4.A02(builder4, C18N.A0c());
                this.A05 = immutableListA025;
                return immutableListA025;
            case 7:
                ImmutableList immutableList6 = this.A08;
                if (immutableList6 != null || !z) {
                    return immutableList6;
                }
                ImmutableList.Builder builder5 = ImmutableList.builder();
                ImmutableList immutableListA055 = this.A0B;
                if (immutableListA055 == null) {
                    immutableListA055 = A05();
                    this.A0B = immutableListA055;
                }
                builder5.addAll(immutableListA055);
                ImmutableList immutableListA026 = C1C4.A02(builder5, C18N.A0c());
                this.A08 = immutableListA026;
                return immutableListA026;
            case 8:
            default:
                throw C18N.A0k();
        }
        ImmutableList immutableList7 = this.A0A;
        if (immutableList7 != null || !z) {
            return immutableList7;
        }
        ImmutableList.Builder builder6 = ImmutableList.builder();
        ImmutableList immutableListA056 = this.A0B;
        if (immutableListA056 == null) {
            immutableListA056 = A05();
            this.A0B = immutableListA056;
        }
        builder6.addAll(immutableListA056);
        ImmutableList immutableListA027 = C1C4.A02(builder6, A04());
        this.A0A = immutableListA027;
        return immutableListA027;
    }

    public static final void A01(PlayerOrigin playerOrigin, AbstractC39108Igg abstractC39108Igg, C6J9 c6j9, boolean z, boolean z2) {
        ImmutableList immutableListA00;
        C0M4 c0m4 = abstractC39108Igg.A0G.A00;
        if (!((C57832iR) c0m4.get()).A01 && ((C57832iR) c0m4.get()).A00()) {
            KZ2 kz2 = new KZ2(playerOrigin, abstractC39108Igg, c6j9, z, z2);
            if (z) {
                ((C4C8) abstractC39108Igg.A01.get()).Cht(kz2, 500L);
                return;
            } else {
                abstractC39108Igg.A0F.postDelayed(kz2, 500L);
                return;
            }
        }
        if (c6j9 == null) {
            throw AnonymousClass001.A0O();
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        EnumC36521HWy enumC36521HWyA00 = HWX.A00(c6j9);
        C1070450z c1070450z = (C1070450z) abstractC39108Igg.A0D.get();
        if (c1070450z != null) {
            if (C18N.A1X(C1070450z.A00(c1070450z), 36310899065489102L)) {
                C24750yX.A0F(builder);
                immutableListA00 = abstractC39108Igg.A06();
            } else {
                C24750yX.A0F(builder);
                C24750yX.A0B(c6j9.A01);
                immutableListA00 = abstractC39108Igg.A00(enumC36521HWyA00, true);
            }
            if (immutableListA00 != null) {
                builder.addAll(immutableListA00);
            }
            if (z) {
                builder.addAll(ImmutableList.m410of());
            }
        }
    }

    public static final void A02(RichVideoPlayer richVideoPlayer, AbstractC39108Igg abstractC39108Igg, C6J9 c6j9, InterfaceC44137Krh interfaceC44137Krh, boolean z) {
        ImmutableList immutableListM412of;
        Context contextA0B = AbstractC93734aB.A0B(richVideoPlayer);
        EnumC36521HWy enumC36521HWyA00 = HWX.A00(c6j9);
        abstractC39108Igg.A00 = contextA0B;
        C273318u.A01(contextA0B, 98486);
        abstractC39108Igg.A01 = C273318u.A00(16425);
        abstractC39108Igg.A02 = C273518x.A00(114767);
        abstractC39108Igg.A0D = new C43226KbD(richVideoPlayer, 27);
        if (richVideoPlayer.A0H(AbstractC39161Ihi.class) == null && richVideoPlayer.A0H(VideoPlugin.class) == null) {
            richVideoPlayer.hashCode();
        }
        abstractC39108Igg.hashCode();
        richVideoPlayer.hashCode();
        HWV hwv = richVideoPlayer.A06;
        AbstractC18990nK.A00(hwv != null ? hwv.A01 : null);
        C24750yX.A0B(c6j9.A01);
        if ((abstractC39108Igg instanceof C39104Igc) || (abstractC39108Igg instanceof C39103Igb)) {
            immutableListM412of = ImmutableList.m412of((Object) VideoPlugin.class, (Object) CoverImagePlugin.class);
            C24750yX.A0C(immutableListM412of);
        } else if (abstractC39108Igg instanceof C39101IgZ) {
            C24750yX.A0G(enumC36521HWyA00, 0);
            ((C39101IgZ) abstractC39108Igg).A03.getValue();
            immutableListM412of = ImmutableList.m412of((Object) VideoPlugin.class, (Object) CoverImagePlugin.class);
            C24750yX.A0C(immutableListM412of);
        } else {
            immutableListM412of = abstractC39108Igg.A0C;
            if (immutableListM412of == null) {
                immutableListM412of = ImmutableList.m410of();
                abstractC39108Igg.A0C = immutableListM412of;
            }
        }
        richVideoPlayer.A0G().A02(immutableListM412of);
        abstractC39108Igg.A0D.get();
        ImmutableList.Builder builder = ImmutableList.builder();
        ImmutableList immutableListA00 = abstractC39108Igg.A00(enumC36521HWyA00, z);
        if (immutableListA00 != null) {
            builder.addAll(immutableListA00);
            ImmutableList immutableListBuild = ImmutableList.builder().build();
            if (immutableListBuild != null) {
                builder.addAll(immutableListBuild);
            }
            ImmutableList immutableListBuild2 = builder.build();
            if (immutableListBuild2 != null && !immutableListBuild2.isEmpty()) {
                Iterator<E> it = immutableListBuild2.iterator();
                while (it.hasNext()) {
                    richVideoPlayer.A0R((AbstractC36482HUz) it.next());
                }
            }
            if (c6j9.A04()) {
                C119065j5 c119065j5 = (C119065j5) abstractC39108Igg.A02.get();
                if (!c119065j5.A01) {
                    ((MobileConfigUnsafeContext) c119065j5.A02).AcD(C1DO.A0A, 36314949218346197L);
                    c119065j5.A01 = true;
                }
            }
            if (abstractC39108Igg.A0E) {
                richVideoPlayer.A0R(new C39158Ihb(contextA0B));
            }
            if (richVideoPlayer.A0A != null) {
                richVideoPlayer.A0A = null;
            }
            richVideoPlayer.A0A = interfaceC44137Krh;
            if (interfaceC44137Krh != null) {
                HWV hwvA0G = richVideoPlayer.A0G();
                hwvA0G.A02 = interfaceC44137Krh;
                for (AbstractC36482HUz abstractC36482HUz : hwvA0G.A07) {
                    if (abstractC36482HUz instanceof C7Lo) {
                        ((C7Lo) abstractC36482HUz).A0i(interfaceC44137Krh);
                    }
                }
            }
            richVideoPlayer.A0G().A01 = abstractC39108Igg;
        }
    }

    private ImmutableList A03() {
        if (this instanceof C39103Igb) {
            C39103Igb c39103Igb = (C39103Igb) this;
            FbUserSession fbUserSession = C19p.A07;
            return AbstractC93734aB.A0y(new C39154IhV(C273418w.A04(c39103Igb.A02), c39103Igb.A00));
        }
        if (this instanceof C39101IgZ) {
            return ((AbstractC39108Igg) ((C39101IgZ) this).A03.getValue()).A03();
        }
        if (!(this instanceof C39102Iga)) {
            return C18N.A0c();
        }
        C39102Iga c39102Iga = (C39102Iga) this;
        VideoPlugin videoPlugin = new VideoPlugin((Context) C273418w.A0D(c39102Iga.A01));
        LoadingSpinnerPlugin loadingSpinnerPlugin = new LoadingSpinnerPlugin((Context) C273418w.A0D(c39102Iga.A01));
        Context context = (Context) C273418w.A0D(c39102Iga.A01);
        CallerContext callerContext = C39102Iga.A02;
        C24750yX.A0D(callerContext);
        ImmutableList immutableListM413of = ImmutableList.m413of((Object) videoPlugin, (Object) loadingSpinnerPlugin, (Object) new CoverImagePlugin(context, callerContext));
        C24750yX.A0C(immutableListM413of);
        return immutableListM413of;
    }

    private ImmutableList A04() {
        Object next;
        C39153IhT c39153IhT;
        if (this instanceof C39104Igc) {
            C39104Igc c39104Igc = (C39104Igc) this;
            ImmutableList.Builder builder = ImmutableList.builder();
            Context context = c39104Igc.A00;
            C138286dl c138286dl = new C138286dl(context);
            CallerContext callerContext = C39104Igc.A05;
            C24750yX.A0D(callerContext);
            CoverImagePlugin coverImagePlugin = new CoverImagePlugin(context, callerContext);
            Fragment fragment = c39104Igc.A01;
            InterfaceC44356KvJ interfaceC44356KvJ = c39104Igc.A04;
            C24750yX.A0G(context, 1);
            C24750yX.A0G(interfaceC44356KvJ, 3);
            C39143IhH c39143IhH = new C39143IhH(context, null, 0);
            c39143IhH.A02 = fragment;
            c39143IhH.A04 = interfaceC44356KvJ;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            builder.add((Object[]) new AbstractC36482HUz[]{c138286dl, coverImagePlugin, c39143IhH});
            C1070450z c1070450z = (C1070450z) c39104Igc.A0D.get();
            if (c1070450z != null && C18N.A1X(C1070450z.A00(c1070450z), 36311161054038931L)) {
                C39160Ihg c39160Ihg = new C39160Ihg(context);
                c39160Ihg.A02 = AbstractC22352AkD.A0L(context);
                c39160Ihg.A00 = Integer.MIN_VALUE;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                builder.add((Object) c39160Ihg);
            }
            if (C273418w.A0K(c39104Igc.A03)) {
                builder.add((Object) new C39158Ihb(context));
            }
            return C1C4.A01(builder);
        }
        if (!(this instanceof C39103Igb)) {
            if (!(this instanceof C39101IgZ)) {
                return C18N.A0c();
            }
            C39101IgZ c39101IgZ = (C39101IgZ) this;
            ImmutableList immutableListA04 = ((AbstractC39108Igg) c39101IgZ.A03.getValue()).A04();
            if (c39101IgZ.A05 || c39101IgZ.A04) {
                ImmutableList.Builder builder2 = ImmutableList.builder();
                Iterator<E> it = immutableListA04.iterator();
                while (it.hasNext()) {
                    Object next2 = it.next();
                    if (!(next2 instanceof C39153IhT)) {
                        builder2.add(next2);
                    }
                }
                return C1C4.A01(builder2);
            }
            Iterator<E> it2 = immutableListA04.iterator();
            do {
                next = null;
                if (!it2.hasNext()) {
                    break;
                }
                next = it2.next();
            } while (!(next instanceof C39153IhT));
            if ((next instanceof C39153IhT) && (c39153IhT = (C39153IhT) next) != null) {
                c39153IhT.A01 = c39101IgZ.A01;
            }
            return immutableListA04;
        }
        C39103Igb c39103Igb = (C39103Igb) this;
        ImmutableList.Builder builder3 = ImmutableList.builder();
        Context context2 = c39103Igb.A00;
        XappCoverImagePlugin xappCoverImagePlugin = new XappCoverImagePlugin(context2, C39103Igb.A04);
        xappCoverImagePlugin.A00 = c39103Igb.A03;
        C39153IhT c39153IhT2 = new C39153IhT(context2, null, 0);
        c39153IhT2.A02 = (C188728ux) C272118f.A01(69208);
        c39153IhT2.A0D(C01932._name_removed__res_0x7f1e07ed);
        FbUserSession fbUserSessionA08 = C1BN.A08(AbstractC272018e.A07(context2, 65552));
        AbstractC36436HSr.A1R(new C39141IhD(fbUserSessionA08, c39153IhT2), c39153IhT2);
        C39140IhC.A03(c39153IhT2, 79);
        VideoStateButton videoStateButton = (VideoStateButton) AbstractC07540Bh.A02(c39153IhT2, R.id._name_removed__res_0x7f0b183d);
        c39153IhT2.A03 = videoStateButton;
        c39153IhT2.A00 = 0;
        videoStateButton.setOnClickListener(new ViewOnClickListenerC42231Jzo(fbUserSessionA08, c39153IhT2));
        AbstractC36436HSr.A13(context2.getResources(), videoStateButton, 2132035213);
        AbstractC36435HSq.A1S(videoStateButton);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        LoadingSpinnerPlugin loadingSpinnerPlugin = new LoadingSpinnerPlugin(context2);
        C39148IhO c39148IhO = new C39148IhO(context2, null, 0);
        c39148IhO.A02 = "";
        c39148IhO.A01 = (C36480HUx) C272118f.A01(101334);
        c39148IhO.A0D(C01932._name_removed__res_0x7f1e07e8);
        AbstractC36436HSr.A1R(new C39141IhD(C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A07(context2, 65552)), c39148IhO), c39148IhO);
        C39140IhC.A03(c39148IhO, 78);
        c39148IhO.A00 = AbstractC36436HSr.A0j(c39148IhO, R.id._name_removed__res_0x7f0b1832);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C39152IhS c39152IhS = new C39152IhS(context2);
        c39152IhS.A0D(C01932._name_removed__res_0x7f1e07ec);
        FbUserSession fbUserSessionA06 = C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A07(AbstractC93734aB.A0B(c39152IhS), 65552));
        AbstractC36436HSr.A1R(new C39141IhD(fbUserSessionA06, c39152IhS), c39152IhS);
        GlyphView glyphView = (GlyphView) AbstractC07540Bh.A02(c39152IhS, R.id._name_removed__res_0x7f0b0f36);
        c39152IhS.A00 = glyphView;
        C24750yX.A0F(glyphView);
        glyphView.setOnClickListener(new ViewOnClickListenerC42230Jzn(fbUserSessionA06, c39152IhS));
        builder3.add((Object[]) new AbstractC36482HUz[]{xappCoverImagePlugin, c39153IhT2, loadingSpinnerPlugin, c39148IhO, c39152IhS, new C138286dl(context2)});
        C1070450z c1070450z2 = (C1070450z) c39103Igb.A0D.get();
        if (c1070450z2 != null && C18N.A1X(C1070450z.A00(c1070450z2), 36311161054038931L)) {
            C39160Ihg c39160Ihg2 = new C39160Ihg(context2);
            c39160Ihg2.A02 = AbstractC22352AkD.A0L(context2);
            c39160Ihg2.A00 = Integer.MIN_VALUE;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            builder3.add((Object) c39160Ihg2);
        }
        if (C273418w.A0K(c39103Igb.A01)) {
            builder3.add((Object) new C39158Ihb(context2));
        }
        return C1C4.A01(builder3);
    }

    private ImmutableList A05() {
        return this instanceof C39104Igc ? AbstractC93734aB.A0y(new VideoPlugin(((C39104Igc) this).A00)) : this instanceof C39103Igb ? AbstractC93734aB.A0y(new VideoPlugin(((C39103Igb) this).A00)) : this instanceof C39101IgZ ? ((AbstractC39108Igg) ((C39101IgZ) this).A03.getValue()).A05() : C18N.A0c();
    }

    public ImmutableList A06() {
        ImmutableList.Builder builder = ImmutableList.builder();
        if (this.A0E) {
            C24750yX.A0F(builder);
            builder.add((Object) new C39158Ihb(this.A00));
        }
        return builder.build();
    }

    public String A07() {
        return this instanceof C39104Igc ? "FullScreenPluginSelector" : this instanceof C39103Igb ? "DefaultPluginSelector" : this instanceof C39101IgZ ? "OverlapPluginSelector" : "GifPluginSelector";
    }
}

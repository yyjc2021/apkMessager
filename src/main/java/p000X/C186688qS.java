package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.net.ConnectivityManager;
import android.net.NetworkRequest;
import android.os.Looper;
import android.text.TextPaint;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.componentcreator.threadview.initparams.ThreadViewAiBotParamsMetadata;
import com.facebook.messaging.presence.plugins.typingindicator.composerlifecycle.TypingIndicatorComposerLifecycleImplementation;
import com.facebook.messaging.rtc.incall.impl.expression.effectbar.EffectBarView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.Mailbox;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.presence.note.animatedemoji.NotesAnimatedEmoji;
import com.facebook.rsys.camera.gen.CameraProxy;
import com.facebook.rsys.devxcallagent.gen.DevXAgentCallConfig;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.reactions.model.Reaction;
import com.facebook.xapp.messaging.reactions.multi.model.MessageReactionCount;
import com.facebook.xapp.messaging.reactions.multi.model.MessageReactionsCount;
import com.facebook.xapp.messaging.reactions.reactors.model.Reactor;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.facebook.xapp.messaging.threadview.theme.event.OnThemeChanged;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableMultimap;
import com.mapbox.mapboxsdk.C0424R;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import redex.C$StoreFenceHelper;

/* renamed from: X.8qS */
/* loaded from: classes5.dex */
public final class C186688qS extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f452$t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C186688qS(int i, Object obj, Object obj2) {
        super(0);
        this.f452$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    public static Object A00(C169147vR c169147vR, C186688qS c186688qS) {
        List list = (List) c186688qS.A00;
        C24750yX.A0G(list, 0);
        if (!list.equals(c169147vR.A00)) {
            c169147vR.A00 = list;
            c169147vR.A01.setShader(!C18O.A1U(list.size(), 2) ? null : new LinearGradient(0.0f, 0.0f, 0.0f, ((HTD) C272118f.A01(67301)).A05(), AbstractC12100Xa.A18(c169147vR.A00), (float[]) null, Shader.TileMode.CLAMP));
        }
        return new C2JO(new C8sD(17));
    }

    /* JADX WARN: Code restructure failed: missing block: B:435:0x0697, code lost:
    
        if (r6 == null) goto L436;
     */
    /* JADX WARN: Code restructure failed: missing block: B:480:0x079e, code lost:
    
        if (r5 == 0) goto L481;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:388:0x04d2  */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v15, types: [X.84N, X.AfE] */
    /* JADX WARN: Type inference failed for: r5v19, types: [X.7t8, X.AhA] */
    /* JADX WARN: Type inference failed for: r5v23, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* JADX WARN: Type inference failed for: r5v34 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        C1YE c1ye;
        ?? c51730OzX;
        Object c186278pj;
        C137996dH c137996dH;
        CameraProxy cameraProxy;
        Context contextAZ5;
        FbUserSession fbUserSessionAo4;
        C4H5 c4h5Adn;
        InterfaceC90084Ig interfaceC90084IgAr1;
        ThreadKey threadKeyBIw;
        InterfaceC22348Ak9 interfaceC22348Ak9Af7;
        C29974E3p c29974E3p;
        C144596p5 c144596p5;
        ThreadKey threadKeyBIw2;
        Integer num;
        float f;
        try {
            switch (this.f452$t) {
                case 0:
                    int iCeil = ((Number) this.A00) != null ? (int) Math.ceil(r1.intValue() / 0.75f) : 8;
                    return this.A01 == EnumC145746rC.A03 ? new HashMap(iCeil, 0.75f) : new ConcurrentHashMap(iCeil, 0.75f, 4);
                case 1:
                    ConnectivityManager connectivityManager = AbstractC185858on.A00;
                    if (connectivityManager != null) {
                        connectivityManager.registerNetworkCallback((NetworkRequest) this.A01, (ConnectivityManager.NetworkCallback) this.A00);
                    }
                    return C0Es.A00;
                case 2:
                    ConnectivityManager connectivityManager2 = AbstractC185858on.A00;
                    if (connectivityManager2 != null) {
                        connectivityManager2.requestNetwork((NetworkRequest) this.A01, (ConnectivityManager.NetworkCallback) this.A00);
                    }
                    return C0Es.A00;
                case 3:
                    C8EZ c8ez = (C8EZ) AbstractC93744aC.A0f((C1Ae) this.A00, 66402);
                    C174528Cw c174528Cw = (C174528Cw) this.A01;
                    FbUserSession fbUserSession = c174528Cw.A0A;
                    C174528Cw.A03(c174528Cw);
                    return c8ez.A00(fbUserSession);
                case 4:
                    FbUserSession fbUserSession2 = C19p.A07;
                    C8EQ c8eq = (C8EQ) this.A01;
                    FbUserSession fbUserSessionA06 = C1BN.A06((InterfaceC90234Iy) c8eq.A03.A00.get());
                    C8EZ c8ez2 = (C8EZ) AbstractC272018e.A09(((C1Ae) this.A00).A00.A00, 66402);
                    c8eq.A00.A00.get();
                    return c8ez2.A00(fbUserSessionA06);
                case 5:
                    C8HU c8hu = (C8HU) this.A00;
                    AbstractC93754aD.A0I(c8hu.A0O).post(new ARW((C8Hn) this.A01, c8hu));
                    return C0Es.A00;
                case 6:
                    C8HU c8hu2 = (C8HU) this.A00;
                    AbstractC93754aD.A0I(c8hu2.A0O).post(new ARX((C8Hn) this.A01, c8hu2));
                    return C0Es.A00;
                case 7:
                    f = ((C6G5) this.A01).A00;
                    if (f == -1.0f) {
                        f = (2.0f * C18N.A0F(((C479229a) this.A00).A06.A0C).getDisplayMetrics().density) + 0.5f;
                    }
                    return Float.valueOf(f);
                case 8:
                    f = ((C6G5) this.A01).A01;
                    if (f == -1.0f) {
                        f = (2.0f * C18N.A0F(((C479229a) this.A00).A06.A0C).getDisplayMetrics().density) + 0.5f;
                    }
                    return Float.valueOf(f);
                case 9:
                    C120745md c120745md = (C120745md) this.A01;
                    C120595mH c120595mH = c120745md.A01;
                    if (c120595mH != null) {
                        c120595mH.A00 = new C121145nH((C2JG) this.A00);
                    }
                    return new C2JO(new C22450Alq(c120745md, 13));
                case 10:
                    ((C120855mo) this.A00).A02(C0RG.A0Y, ((C120825ml) this.A01).A00, 0);
                    return C0Es.A00;
                case 11:
                    MutableLiveData mutableLiveData = new MutableLiveData();
                    ((C119785km) this.A01).A00((FbUserSession) this.A00);
                    return mutableLiveData;
                case 12:
                    C168827uu c168827uu = (C168827uu) this.A00;
                    C1512972b c1512972b = (C1512972b) this.A01;
                    long jA0w = c1512972b.A01.A0w();
                    C72W c72w = c1512972b.A07;
                    C168827uu.A00(c168827uu, c72w != null ? c72w.A06 : null, null, jA0w, 7L, 2L, c72w != null ? AbstractC165627oS.A1V(c72w.A0C ? 1 : 0) : false);
                    return C0Es.A00;
                case 13:
                    C168827uu c168827uu2 = (C168827uu) this.A00;
                    C1512972b c1512972b2 = (C1512972b) this.A01;
                    long jA0w2 = c1512972b2.A01.A0w();
                    C72W c72w2 = c1512972b2.A07;
                    C168827uu.A00(c168827uu2, c72w2 != null ? c72w2.A06 : null, null, jA0w2, 7L, 3L, true);
                    return C0Es.A00;
                case 14:
                    C113065Rv c113065Rv = (C113065Rv) this.A01;
                    if (C24750yX.areEqual(c113065Rv.A01, "click_profile") || C24750yX.areEqual(c113065Rv.A01, "click_profile_context_menu")) {
                        AbstractC93744aC.A0O(c113065Rv.A03).flowMarkPoint(c113065Rv.A00, "dismiss_profile");
                        C29673DwS c29673DwS = new C29673DwS(c113065Rv, 9);
                        if (c113065Rv.A00 != 0) {
                            c29673DwS.invoke();
                        }
                    }
                    return C0Es.A00;
                case 15:
                    C177748Wt c177748Wt = (C177748Wt) this.A01;
                    C2JG c2jg = (C2JG) this.A00;
                    ImmutableMap.Builder builder = new ImmutableMap.Builder(4);
                    LinkedHashMap linkedHashMapA04 = C05A.A04(c177748Wt.A01);
                    for (Object obj : (Iterable) c2jg.A00()) {
                        Object objRemove = linkedHashMapA04.remove(obj);
                        if (objRemove != null) {
                            builder.put(obj, objRemove);
                        }
                    }
                    Iterator it = linkedHashMapA04.entrySet().iterator();
                    while (it.hasNext()) {
                        builder.put(AnonymousClass001.A13(it));
                    }
                    ImmutableMap immutableMapBuild = builder.build();
                    Set setKeySet = immutableMapBuild.keySet();
                    C24750yX.A0C(setKeySet);
                    c2jg.A03(setKeySet);
                    ImmutableList immutableListAsList = ((ImmutableCollection) immutableMapBuild.values()).asList();
                    C24750yX.A0C(immutableListAsList);
                    return immutableListAsList;
                case 16:
                    return C32391Zs.A00((FbUserSession) this.A00, (C32391Zs) ((C183408k9) this.A01).A01.A00.get(), 777765580);
                case 17:
                    AbstractC272018e.A05(100886);
                    return new GJH(((C5QX) this.A01).A00, (Context) this.A00);
                case 18:
                    AbstractC272018e.A05(100887);
                    return new C27339Csy(((C5QX) this.A01).A00, (Context) this.A00);
                case 19:
                    C146156s1 c146156s1 = (C146156s1) this.A01;
                    InterfaceC89594Fw interfaceC89594Fw = C146156s1.A0m;
                    C144816pR c144816pR = c146156s1.A0C;
                    c144816pR.A03 = new C169247vc((C2JG) this.A00);
                    C144856pV c144856pV = c144816pR.A0O;
                    C144836pT c144836pT = c144816pR.A0I;
                    C24750yX.A0G(c144836pT, 0);
                    c144856pV.A01 = new WeakReference(c144836pT);
                    C144816pR.A00(c144836pT.A00, null, c144856pV.A00, null, null, null, null);
                    c144816pR.A0L.A00(c144816pR.A0K);
                    return new C2JO(new C22382Aki(c146156s1, 9));
                case 20:
                    C146156s1 c146156s12 = (C146156s1) this.A01;
                    InterfaceC89594Fw interfaceC89594Fw2 = C146156s1.A0m;
                    C169147vR c169147vR = c146156s12.A0R;
                    return c169147vR != null ? A00(c169147vR, this) : new C2JO(new C8sD(17));
                case 21:
                    C146156s1 c146156s13 = (C146156s1) this.A01;
                    InterfaceC89594Fw interfaceC89594Fw3 = C146156s1.A0m;
                    c146156s13.A0F.Cjl(new OnThemeChanged((ThreadThemeInfo) this.A00));
                    return new C2JO(new C8sD(18));
                case 22:
                    ThreadThemeInfo threadThemeInfo = (ThreadThemeInfo) this.A00;
                    C146156s1 c146156s14 = (C146156s1) this.A01;
                    InterfaceC89594Fw interfaceC89594Fw4 = C146156s1.A0m;
                    FbUserSession fbUserSession3 = c146156s14.A00;
                    HeterogeneousMap heterogeneousMap = c146156s14.A0H;
                    C24750yX.A0G(fbUserSession3, 2);
                    C24750yX.A0G(heterogeneousMap, 3);
                    ThreadViewAiBotParamsMetadata threadViewAiBotParamsMetadata = (ThreadViewAiBotParamsMetadata) heterogeneousMap.A00(ThreadViewAiBotParamsMetadata.A10);
                    C147606uW c147606uW = (C147606uW) C1C7.A02(null, fbUserSession3, 68023);
                    c51730OzX = 0;
                    c51730OzX = 0;
                    c51730OzX = 0;
                    c51730OzX = 0;
                    c51730OzX = 0;
                    return ((threadViewAiBotParamsMetadata != null && threadViewAiBotParamsMetadata.A0P) || threadThemeInfo == null || (c186278pj = threadThemeInfo.A0V) == null || c147606uW.A02 || !C18N.A1X(c147606uW.A01, 72342281650184742L)) ? c51730OzX : c186278pj;
                case 23:
                    ThreadThemeInfo threadThemeInfo2 = (ThreadThemeInfo) this.A00;
                    C146156s1 c146156s15 = (C146156s1) this.A01;
                    InterfaceC89594Fw interfaceC89594Fw5 = C146156s1.A0m;
                    HeterogeneousMap heterogeneousMap2 = c146156s15.A0H;
                    C24750yX.A0G(heterogeneousMap2, 2);
                    ThreadViewAiBotParamsMetadata threadViewAiBotParamsMetadata2 = (ThreadViewAiBotParamsMetadata) heterogeneousMap2.A00(ThreadViewAiBotParamsMetadata.A10);
                    c51730OzX = 0;
                    if (threadViewAiBotParamsMetadata2 != null && threadViewAiBotParamsMetadata2.A0P) {
                        return null;
                    }
                    if (threadThemeInfo2 != null) {
                        return threadThemeInfo2.A0W;
                    }
                case 24:
                    MigColorScheme migColorScheme = (MigColorScheme) this.A00;
                    C146156s1 c146156s16 = (C146156s1) this.A01;
                    InterfaceC89594Fw interfaceC89594Fw6 = C146156s1.A0m;
                    HeterogeneousMap heterogeneousMap3 = c146156s16.A0H;
                    C24750yX.A0G(migColorScheme, 0);
                    C24750yX.A0G(heterogeneousMap3, 1);
                    ThreadViewAiBotParamsMetadata threadViewAiBotParamsMetadata3 = (ThreadViewAiBotParamsMetadata) heterogeneousMap3.A00(ThreadViewAiBotParamsMetadata.A10);
                    return Integer.valueOf((threadViewAiBotParamsMetadata3 == null || !threadViewAiBotParamsMetadata3.A0Q) ? migColorScheme.BHB() : 0);
                case 25:
                    C146156s1 c146156s17 = (C146156s1) this.A01;
                    C479229a c479229a = (C479229a) this.A00;
                    InterfaceC89594Fw interfaceC89594Fw7 = C146156s1.A0m;
                    C146086rt c146086rt = c146156s17.A0A;
                    Context context = c479229a.A06.A0C;
                    C24750yX.A0C(context);
                    C6BA c6ba = c146156s17.A0B;
                    ThreadKey threadKey = c146156s17.A05;
                    MailboxThreadSourceKey mailboxThreadSourceKey = c146156s17.A0L;
                    return c146086rt.A00(context, c146156s17.A00, c146156s17.A01, c146156s17.A02, threadKey, c146156s17.A07, c146156s17.A08, c6ba, c146156s17.A0D, c146156s17.A0E, c146156s17.A0F, c146156s17.A0H, c146156s17.A0I, c146156s17.A0J, c146156s17.A0K, mailboxThreadSourceKey, c146156s17.A0P, c146156s17.A0S, c146156s17.A0U, false);
                case 26:
                    Object obj2 = this.A00;
                    C144736pJ c144736pJ = (C144736pJ) this.A01;
                    C24750yX.A0G(obj2, 0);
                    if (c144736pJ != null) {
                        num = C0RG.A00;
                    } else {
                        if (!C18N.A1X(C1CO.A08(), 36315833979054393L)) {
                            return new AMM();
                        }
                        c144736pJ = null;
                        num = C0RG.A01;
                    }
                    return new C168127ti(c144736pJ, num);
                case 27:
                    return new C167567sk((FbUserSession) this.A00, (ThreadKey) this.A01);
                case 28:
                    final C149256xQ c149256xQ = (C149256xQ) this.A01;
                    InterfaceC22349AkA interfaceC22349AkA = c149256xQ.A0W;
                    final C62082rd c62082rdAo0 = interfaceC22349AkA.Ao0();
                    final ThreadKey threadKeyBIw3 = interfaceC22349AkA.BIw();
                    final C4H5 c4h5Adn2 = interfaceC22349AkA.Adn();
                    final FbUserSession fbUserSessionAo42 = interfaceC22349AkA.Ao4();
                    final InterfaceC875945w interfaceC875945wAmx = interfaceC22349AkA.Amx();
                    final InterfaceC164637mW interfaceC164637mW = (InterfaceC164637mW) this.A00;
                    return new AbstractC187148rG(fbUserSessionAo42, c62082rdAo0, threadKeyBIw3, c149256xQ, c4h5Adn2, interfaceC875945wAmx, interfaceC164637mW) { // from class: X.7pH
                        public final /* synthetic */ C149256xQ A00;
                        public final /* synthetic */ InterfaceC164637mW A01;

                        {
                            this.A01 = interfaceC164637mW;
                        }

                        @Override // p000X.AbstractC187148rG
                        public void A01(ImmutableList.Builder builder2) {
                            InterfaceC22349AkA interfaceC22349AkA2 = this.A00.A0W;
                            FbUserSession fbUserSessionAo43 = interfaceC22349AkA2.Ao4();
                            C24750yX.A0G(fbUserSessionAo43, 0);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            C24750yX.A0G(interfaceC22349AkA2.AZ5(), 0);
                            InterfaceC164637mW interfaceC164637mW2 = this.A01;
                            C24750yX.A0G(interfaceC164637mW2, 0);
                            C62082rd c62082rdAo02 = interfaceC22349AkA2.Ao0();
                            C24750yX.A0G(c62082rdAo02, 0);
                            ThreadKey threadKeyBIw4 = interfaceC22349AkA2.BIw();
                            C24750yX.A0G(threadKeyBIw4, 0);
                            builder2.add(new O13(fbUserSessionAo43, c62082rdAo02, threadKeyBIw4, interfaceC164637mW2));
                            C35879H5r c35879H5r = new C35879H5r();
                            c35879H5r.A00 = fbUserSessionAo43;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            builder2.add((Object) c35879H5r);
                            AIV aiv = new AIV();
                            aiv.A00 = fbUserSessionAo43;
                            aiv.A01 = c62082rdAo02;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            AbstractC187148rG.A00(fbUserSessionAo43, c62082rdAo02, builder2, aiv);
                            C4H5 c4h5Adn3 = interfaceC22349AkA2.Adn();
                            HeterogeneousMap heterogeneousMapBIu = interfaceC22349AkA2.BIu();
                            C18O.A1M(c4h5Adn3, 2, heterogeneousMapBIu);
                            C21355AIl c21355AIl = new C21355AIl();
                            c21355AIl.A01 = threadKeyBIw4;
                            c21355AIl.A02 = c4h5Adn3;
                            c21355AIl.A00 = fbUserSessionAo43;
                            c21355AIl.A03 = heterogeneousMapBIu;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            builder2.add((Object) c21355AIl);
                            View view = c62082rdAo02.mView;
                            C21349AIf c21349AIf = new C21349AIf();
                            c21349AIf.A01 = fbUserSessionAo43;
                            c21349AIf.A00 = view;
                            c21349AIf.A02 = threadKeyBIw4;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            builder2.add((Object) c21349AIf);
                            AIP aip = new AIP();
                            aip.A00 = c4h5Adn3;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            builder2.add((Object) aip);
                            builder2.add(new C35881H5t(fbUserSessionAo43, threadKeyBIw4));
                            C21353AIj c21353AIj = new C21353AIj();
                            c21353AIj.A00 = fbUserSessionAo43;
                            c21353AIj.A01 = c62082rdAo02;
                            c21353AIj.A02 = threadKeyBIw4;
                            c21353AIj.A03 = interfaceC164637mW2;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            builder2.add((Object) c21353AIj);
                            C0X0 parentFragmentManager = c62082rdAo02.getParentFragmentManager();
                            C21350AIg c21350AIg = new C21350AIg();
                            c21350AIg.A01 = fbUserSessionAo43;
                            c21350AIg.A00 = parentFragmentManager;
                            c21350AIg.A02 = threadKeyBIw4;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            builder2.add((Object) c21350AIg);
                            C0X0 parentFragmentManager2 = c62082rdAo02.getParentFragmentManager();
                            DWP dwp = new DWP();
                            dwp.A00 = parentFragmentManager2;
                            dwp.A01 = fbUserSessionAo43;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            builder2.add((Object) dwp);
                            C21347AId c21347AId = new C21347AId();
                            c21347AId.A01 = c62082rdAo02;
                            c21347AId.A02 = threadKeyBIw4;
                            c21347AId.A00 = fbUserSessionAo43;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            builder2.add((Object) c21347AId);
                            InterfaceC90084Ig interfaceC90084IgAr12 = interfaceC22349AkA2.Ar1();
                            C0X0 c0x0BjJ = interfaceC90084IgAr12.BjJ();
                            C21352AIi c21352AIi = new C21352AIi();
                            c21352AIi.A01 = fbUserSessionAo43;
                            c21352AIi.A02 = threadKeyBIw4;
                            c21352AIi.A00 = c0x0BjJ;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            builder2.add((Object) c21352AIi);
                            AIQ aiq = new AIQ();
                            aiq.A00 = fbUserSessionAo43;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            builder2.add((Object) aiq);
                            AIO aio = new AIO();
                            aio.A00 = fbUserSessionAo43;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            builder2.add((Object) aio);
                            AIM aim = new AIM();
                            aim.A00 = fbUserSessionAo43;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            builder2.add((Object) aim);
                            builder2.add(new DWQ(fbUserSessionAo43, c62082rdAo02, threadKeyBIw4));
                            C0X0 parentFragmentManager3 = c62082rdAo02.getParentFragmentManager();
                            C21346AIc c21346AIc = new C21346AIc();
                            c21346AIc.A01 = fbUserSessionAo43;
                            c21346AIc.A00 = parentFragmentManager3;
                            c21346AIc.A02 = threadKeyBIw4;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            builder2.add((Object) c21346AIc);
                            AIT ait = new AIT();
                            ait.A00 = fbUserSessionAo43;
                            ait.A01 = threadKeyBIw4;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            builder2.add((Object) ait);
                            AIU aiu = new AIU();
                            aiu.A00 = fbUserSessionAo43;
                            aiu.A01 = threadKeyBIw4;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            builder2.add((Object) aiu);
                            AIS ais = new AIS();
                            ais.A00 = fbUserSessionAo43;
                            ais.A01 = threadKeyBIw4;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            builder2.add((Object) ais);
                            View view2 = c62082rdAo02.mView;
                            C21345AIb c21345AIb = new C21345AIb();
                            c21345AIb.A00 = view2;
                            c21345AIb.A02 = threadKeyBIw4;
                            c21345AIb.A01 = fbUserSessionAo43;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            builder2.add((Object) c21345AIb);
                            C21351AIh c21351AIh = new C21351AIh();
                            c21351AIh.A00 = c62082rdAo02;
                            c21351AIh.A01 = threadKeyBIw4;
                            c21351AIh.A02 = interfaceC164637mW2;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            builder2.add((Object) c21351AIh);
                            AIR air = new AIR();
                            air.A00 = threadKeyBIw4;
                            air.A01 = interfaceC90084IgAr12;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            builder2.add((Object) air);
                            C35880H5s c35880H5s = new C35880H5s();
                            c35880H5s.A00 = fbUserSessionAo43;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            builder2.add((Object) c35880H5s);
                            super.A01(builder2);
                        }
                    };
                case 29:
                    C3Jk c3Jk = new C3Jk(new C2YD(), C2YE.A00);
                    c3Jk.A01(new C29974E3p(9, this.A01, this.A00));
                    return c3Jk.A00();
                case 30:
                    C149256xQ c149256xQ2 = (C149256xQ) this.A01;
                    InterfaceC22349AkA interfaceC22349AkA2 = c149256xQ2.A0W;
                    contextAZ5 = interfaceC22349AkA2.AZ5();
                    c4h5Adn = interfaceC22349AkA2.Adn();
                    fbUserSessionAo4 = interfaceC22349AkA2.Ao4();
                    interfaceC90084IgAr1 = interfaceC22349AkA2.Ar1();
                    threadKeyBIw = interfaceC22349AkA2.BIw();
                    interfaceC22348Ak9Af7 = interfaceC22349AkA2.Af7();
                    c144596p5 = (C144596p5) c149256xQ2.A05.A00.get();
                    c29974E3p = null;
                    c51730OzX = new C167777t8(contextAZ5, fbUserSessionAo4, threadKeyBIw, c144596p5, c4h5Adn, interfaceC22348Ak9Af7, interfaceC90084IgAr1, C0RG.A00, c29974E3p);
                    InterfaceC22349AkA interfaceC22349AkA3 = (InterfaceC22349AkA) this.A00;
                    C24750yX.A0G(interfaceC22349AkA3, 1);
                    threadKeyBIw2 = interfaceC22349AkA3.BIw();
                    if (threadKeyBIw2.A1J()) {
                        return new C21379AKf(threadKeyBIw2, c51730OzX, interfaceC22349AkA3.Ar1(), AbstractC167417sT.A00(interfaceC22349AkA3));
                    }
                case 31:
                    C149256xQ c149256xQ3 = (C149256xQ) this.A01;
                    InterfaceC22349AkA interfaceC22349AkA4 = c149256xQ3.A0W;
                    Context contextAZ52 = interfaceC22349AkA4.AZ5();
                    final C167057re c167057re = (C167057re) C273318u.A05(contextAZ52, 67095);
                    final C167407sS c167407sS = (C167407sS) C273318u.A05(contextAZ52, 66481);
                    boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322894905363969L);
                    InterfaceC22349AkA interfaceC22349AkA5 = (InterfaceC22349AkA) this.A00;
                    final InterfaceC90084Ig interfaceC90084IgAr12 = interfaceC22349AkA5.Ar1();
                    final ThreadKey threadKeyBIw4 = interfaceC22349AkA5.BIw();
                    final String strA00 = AbstractC167417sT.A00(interfaceC22349AkA5);
                    InterfaceC22136AgM interfaceC22136AgM = new InterfaceC22136AgM(threadKeyBIw4, interfaceC90084IgAr12, strA00) { // from class: X.7sW
                        public final ThreadKey A00;
                        public final InterfaceC90084Ig A01;
                        public final String A02;

                        {
                            C24750yX.A0G(interfaceC90084IgAr12, 1);
                            C24750yX.A0G(threadKeyBIw4, 2);
                            this.A01 = interfaceC90084IgAr12;
                            this.A00 = threadKeyBIw4;
                            this.A02 = strA00;
                        }

                        @Override // p000X.InterfaceC22136AgM
                        public boolean BVO(InterfaceC21908AcS interfaceC21908AcS) {
                            return !AbstractC169587wD.A00(interfaceC21908AcS);
                        }

                        @Override // p000X.InterfaceC22136AgM
                        public void C1R(InterfaceC21908AcS interfaceC21908AcS) {
                            AbstractC272018e.A05(68575);
                            InterfaceC90084Ig interfaceC90084Ig = this.A01;
                            ThreadKey threadKey2 = this.A00;
                            String str = this.A02;
                            C0X0 c0x0BjJ = interfaceC90084Ig.BjJ();
                            if (c0x0BjJ != null) {
                                C157627aL.A00(c0x0BjJ, threadKey2, str);
                            }
                        }
                    };
                    Object value = c149256xQ3.A0J.getValue();
                    C24750yX.A0C(value);
                    final InterfaceC22130AgG interfaceC22130AgG = (InterfaceC22130AgG) value;
                    final C167557si c167557si = new C167557si((C165677oX) c149256xQ3.A0I.getValue());
                    final InterfaceC22284Aj4 interfaceC22284Aj4 = (InterfaceC22284Aj4) c149256xQ3.Ax9().getValue();
                    final C4H5 c4h5Adn3 = interfaceC22349AkA4.Adn();
                    ThreadKey threadKeyBIw5 = interfaceC22349AkA4.BIw();
                    final boolean zA15 = threadKeyBIw5.A15();
                    final boolean z = zA15 || (zAc4 && threadKeyBIw5.A1R());
                    final InterfaceC22136AgM[] interfaceC22136AgMArr = {interfaceC22136AgM, new InterfaceC22136AgM(c167407sS, interfaceC22130AgG, c4h5Adn3, c167557si, interfaceC22284Aj4, c167057re, z, zA15) { // from class: X.7sm
                        public final C167407sS A00;
                        public final InterfaceC90164Io A01;
                        public final InterfaceC22130AgG A02;
                        public final C4H5 A03;
                        public final InterfaceC22133AgJ A04;
                        public final InterfaceC22284Aj4 A05;
                        public final C167057re A06;
                        public final boolean A07;
                        public final boolean A08;

                        {
                            C24750yX.A0G(c167057re, 1);
                            C24750yX.A0G(interfaceC22130AgG, 2);
                            C24750yX.A0G(interfaceC22284Aj4, 4);
                            C24750yX.A0G(c4h5Adn3, 7);
                            C24750yX.A0G(c167407sS, 8);
                            this.A06 = c167057re;
                            this.A02 = interfaceC22130AgG;
                            this.A04 = c167557si;
                            this.A05 = interfaceC22284Aj4;
                            this.A08 = z;
                            this.A03 = c4h5Adn3;
                            this.A00 = c167407sS;
                            this.A07 = zA15;
                            this.A01 = C1CO.A08();
                        }

                        @Override // p000X.InterfaceC22136AgM
                        public boolean BVO(InterfaceC21908AcS interfaceC21908AcS) {
                            C131016Ek c131016Ek = (C131016Ek) interfaceC21908AcS;
                            InterfaceC164647mX interfaceC164647mX = c131016Ek.A00;
                            C167057re c167057re2 = this.A06;
                            c167057re2.A01();
                            if (c167057re2.A00().isEmpty()) {
                                return false;
                            }
                            Capabilities capabilities = c131016Ek.A01.A00;
                            if (!capabilities.A00(18) && !capabilities.A00(139)) {
                                return false;
                            }
                            C24750yX.A0G(interfaceC164647mX, 0);
                            return (C6E4.A01(interfaceC164647mX) ^ true) && this.A04.BWl(interfaceC164647mX);
                        }

                        @Override // p000X.InterfaceC22136AgM
                        public void C1R(InterfaceC21908AcS interfaceC21908AcS) {
                            ImmutableMultimap immutableMultimap;
                            ImmutableCollection immutableCollectionAS3;
                            Reactor reactor;
                            ImmutableList immutableList;
                            C24750yX.A0G(interfaceC21908AcS, 0);
                            C131016Ek c131016Ek = (C131016Ek) interfaceC21908AcS;
                            InterfaceC164647mX interfaceC164647mX = c131016Ek.A00;
                            if (interfaceC164647mX instanceof C131196Ff) {
                                return;
                            }
                            C167057re c167057re2 = this.A06;
                            c167057re2.A01();
                            FbUserSession fbUserSessionA02 = C1BN.A02();
                            C24750yX.A0G(fbUserSessionA02, 0);
                            C2S9 c2s9 = (C2S9) C1C7.A02(null, fbUserSessionA02, 65705);
                            c2s9.A05(new C22406Al6(c2s9, 16), "msg_double_tap_to_like", 0);
                            Long lValueOf = null;
                            List listA00 = c167057re2.A00();
                            InterfaceC22284Aj4 interfaceC22284Aj42 = this.A05;
                            interfaceC22284Aj42.Bg8("double_tap", "reaction", this.A07 ? null : ((Reaction) AbstractC12100Xa.A0U(listA00)).A01, null, null, interfaceC22284Aj42.AVX(interfaceC164647mX));
                            Reaction reaction = (Reaction) AbstractC12100Xa.A0U(listA00);
                            String str = reaction.A01;
                            MessageReactionsCount messageReactionsCount = (MessageReactionsCount) interfaceC164647mX.B09(C6EO.A00);
                            if (messageReactionsCount != null && (immutableList = messageReactionsCount.A01) != null && (!(immutableList instanceof Collection) || !immutableList.isEmpty())) {
                                Iterator<E> it2 = immutableList.iterator();
                                while (it2.hasNext()) {
                                    MessageReactionCount messageReactionCount = (MessageReactionCount) it2.next();
                                    if (C24750yX.areEqual(messageReactionCount.A02, str) && messageReactionCount.A05) {
                                        return;
                                    }
                                }
                            }
                            C6EP c6ep = (C6EP) interfaceC164647mX.B09(C69P.A00);
                            if (c6ep != null && (immutableMultimap = c6ep.A00) != null && c6ep.A02 && (immutableCollectionAS3 = immutableMultimap.AS3()) != null) {
                                Iterator<E> it3 = immutableCollectionAS3.iterator();
                                while (true) {
                                    if (!it3.hasNext()) {
                                        break;
                                    }
                                    Map.Entry entryA13 = AnonymousClass001.A13(it3);
                                    Reaction reaction2 = (Reaction) entryA13.getKey();
                                    if (C24750yX.areEqual(reaction2 != null ? reaction2.A01 : null, str) && (reactor = (Reactor) entryA13.getValue()) != null && reactor.A03) {
                                        int iA08 = C18N.A08(this.A01, 36604369882127517L);
                                        if (iA08 != 0) {
                                            if (iA08 == 1) {
                                                return;
                                            }
                                            if (iA08 == 2) {
                                                AbstractC187088rA abstractC187088rA = (AbstractC187088rA) interfaceC164647mX;
                                                this.A02.CpV(c131016Ek.A01.A00, Long.valueOf(abstractC187088rA.A02), abstractC187088rA.A08, str);
                                                return;
                                            }
                                        }
                                    }
                                }
                            }
                            InterfaceC22130AgG interfaceC22130AgG2 = this.A02;
                            AbstractC187088rA abstractC187088rA2 = (AbstractC187088rA) interfaceC164647mX;
                            String str2 = abstractC187088rA2.A08;
                            if (this.A08) {
                                lValueOf = Long.valueOf(AbstractC204229mh.A00(this.A03, C18N.A1X(this.A01, 36322894905167358L) ? str2 : null, "reaction_message_double_tap"));
                            }
                            interfaceC22130AgG2.A7R(c131016Ek.A01.A00, reaction, lValueOf, Long.valueOf(abstractC187088rA2.A02), str2);
                        }
                    }};
                    return new InterfaceC22136AgM(interfaceC22136AgMArr) { // from class: X.7so
                        public final InterfaceC22136AgM[] A00;

                        {
                            this.A00 = interfaceC22136AgMArr;
                        }

                        @Override // p000X.InterfaceC22136AgM
                        public boolean BVO(InterfaceC21908AcS interfaceC21908AcS) {
                            InterfaceC22136AgM[] interfaceC22136AgMArr2 = this.A00;
                            int i = 0;
                            while (!interfaceC22136AgMArr2[i].BVO(interfaceC21908AcS)) {
                                i++;
                                if (i >= 2) {
                                    return false;
                                }
                            }
                            return true;
                        }

                        @Override // p000X.InterfaceC22136AgM
                        public void C1R(InterfaceC21908AcS interfaceC21908AcS) {
                            C24750yX.A0G(interfaceC21908AcS, 0);
                            InterfaceC22136AgM[] interfaceC22136AgMArr2 = this.A00;
                            int i = 0;
                            do {
                                InterfaceC22136AgM interfaceC22136AgM2 = interfaceC22136AgMArr2[i];
                                if (interfaceC22136AgM2.BVO(interfaceC21908AcS)) {
                                    interfaceC22136AgM2.C1R(interfaceC21908AcS);
                                    return;
                                }
                                i++;
                            } while (i < 2);
                            throw new NoSuchElementException(AbstractC22351AkC.A00(1));
                        }
                    };
                case 32:
                    AbstractC272018e.A05(68493);
                    C149256xQ c149256xQ4 = (C149256xQ) this.A01;
                    InterfaceC22349AkA interfaceC22349AkA6 = c149256xQ4.A0W;
                    return new C167487sb(interfaceC22349AkA6.AZ5(), interfaceC22349AkA6.Ao4(), new C148706wT(interfaceC22349AkA6.BIw()), c149256xQ4.A08, interfaceC22349AkA6.Amx(), ((InterfaceC22349AkA) this.A00).BIu());
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                    AbstractC272018e.A05(68512);
                    C149256xQ c149256xQ5 = (C149256xQ) this.A01;
                    InterfaceC22349AkA interfaceC22349AkA7 = c149256xQ5.A0W;
                    contextAZ5 = interfaceC22349AkA7.AZ5();
                    fbUserSessionAo4 = interfaceC22349AkA7.Ao4();
                    C168227ts c168227ts = new C168227ts(fbUserSessionAo4, contextAZ5);
                    c4h5Adn = interfaceC22349AkA7.Adn();
                    interfaceC90084IgAr1 = interfaceC22349AkA7.Ar1();
                    threadKeyBIw = interfaceC22349AkA7.BIw();
                    interfaceC22348Ak9Af7 = interfaceC22349AkA7.Af7();
                    c29974E3p = new C29974E3p(10, c149256xQ5, c168227ts);
                    c144596p5 = null;
                    c51730OzX = new C167777t8(contextAZ5, fbUserSessionAo4, threadKeyBIw, c144596p5, c4h5Adn, interfaceC22348Ak9Af7, interfaceC90084IgAr1, C0RG.A00, c29974E3p);
                    InterfaceC22349AkA interfaceC22349AkA32 = (InterfaceC22349AkA) this.A00;
                    C24750yX.A0G(interfaceC22349AkA32, 1);
                    threadKeyBIw2 = interfaceC22349AkA32.BIw();
                    if (threadKeyBIw2.A1J()) {
                    }
                case 34:
                    Object obj3 = this.A01;
                    C22549AnT c22549AnT = new C22549AnT(48, AnonymousClass016.A01(new C188458uW(obj3, 27)), C272118f.A01(82952), obj3);
                    C1724983t c1724983t = new C1724983t();
                    c22549AnT.invoke(c1724983t);
                    final Map map = c1724983t.A01;
                    final C0K4 c0k4 = c1724983t.A00;
                    c51730OzX = new InterfaceC22078AfE(map, c0k4) { // from class: X.84N
                        public final Map A00;
                        public final C0K4 A01;

                        {
                            this.A00 = map;
                            this.A01 = c0k4;
                        }

                        @Override // p000X.InterfaceC22078AfE
                        public boolean Buz(View view, InterfaceC1519178w interfaceC1519178w, C113955Wf c113955Wf) {
                            C0K4 c0k42;
                            InterfaceC22078AfE interfaceC22078AfE;
                            C24750yX.A0G(view, 0);
                            C24750yX.A0H(c113955Wf, 1, interfaceC1519178w);
                            if (!(interfaceC1519178w instanceof C130906Du) || (c0k42 = (C0K4) this.A00.get(((C130906Du) interfaceC1519178w).A06)) == null || (interfaceC22078AfE = (InterfaceC22078AfE) c0k42.getValue()) == null || !interfaceC22078AfE.Buz(view, interfaceC1519178w, c113955Wf)) {
                                return ((InterfaceC22078AfE) this.A01.getValue()).Buz(view, interfaceC1519178w, c113955Wf);
                            }
                            return true;
                        }
                    };
                    InterfaceC22349AkA interfaceC22349AkA8 = (InterfaceC22349AkA) this.A00;
                    C24750yX.A0G(interfaceC22349AkA8, 1);
                    ThreadKey threadKeyBIw6 = interfaceC22349AkA8.BIw();
                    if (threadKeyBIw6.A1J()) {
                        return new C21456ANk(threadKeyBIw6, interfaceC22349AkA8.Ar1(), c51730OzX, AbstractC167417sT.A00(interfaceC22349AkA8));
                    }
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                    Context context2 = (Context) this.A00;
                    final C1514672x c1514672x = new C1514672x(context2.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190014));
                    final C1514672x c1514672x2 = new C1514672x(0);
                    final AnonymousClass730 anonymousClass730 = AnonymousClass730.A00;
                    final AnonymousClass731 anonymousClass731 = new AnonymousClass731();
                    C148066vH c148066vH = (C148066vH) this.A01;
                    final AnonymousClass735 anonymousClass735 = new AnonymousClass735(new C1514672x(context2.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19003d)), new C1514672x(context2.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190086)), new C1514672x(context2.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190009)), c148066vH.A01, c148066vH.A03 ? 4 : 5);
                    return new InterfaceC22050Aem(c1514672x, c1514672x2, anonymousClass735, anonymousClass730, anonymousClass731) { // from class: X.737
                        public final InterfaceC22037AeZ A00;
                        public final InterfaceC22037AeZ A01;
                        public final AnonymousClass731 A02;
                        public final AnonymousClass735 A03;
                        public final AnonymousClass730 A04;

                        {
                            C24750yX.A0G(anonymousClass730, 3);
                            this.A00 = c1514672x;
                            this.A01 = c1514672x2;
                            this.A04 = anonymousClass730;
                            this.A02 = anonymousClass731;
                            this.A03 = anonymousClass735;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:10:0x003c  */
                        @Override // p000X.InterfaceC22050Aem
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public int CsF(Resources resources, FbUserSession fbUserSession4, InterfaceC164647mX interfaceC164647mX, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
                            boolean z2;
                            IFJ ifj;
                            ImmutableList immutableList;
                            int iCs9;
                            Long l;
                            C24750yX.A0G(resources, 1);
                            C24750yX.A0G(interfaceC164647mX, 2);
                            C24750yX.A0G(list, 4);
                            boolean zA00 = C6EN.A00(interfaceC164647mX);
                            if (interfaceC21908AcS != null) {
                                AnonymousClass735 anonymousClass7352 = this.A03;
                                if (anonymousClass7352.A04.BWl(interfaceC21908AcS)) {
                                    HeterogeneousMap heterogeneousMap4 = ((C131016Ek) interfaceC21908AcS).A01.A01;
                                    C7JJ c7jj = (C7JJ) heterogeneousMap4.A00(C7JJ.A01);
                                    int iCs92 = 0;
                                    if (c7jj != null) {
                                        z2 = c7jj.A00;
                                    }
                                    C6CQ c6cq = (C6CQ) heterogeneousMap4.A00(C6CQ.A03);
                                    if (c6cq != null && (l = c6cq.A01) != null && l.longValue() > 0) {
                                        iCs92 = anonymousClass7352.A01.Cs9(resources);
                                    }
                                    MessageReactionsCount messageReactionsCount = (MessageReactionsCount) interfaceC164647mX.B09(C6EO.A00);
                                    int i2 = anonymousClass7352.A00;
                                    if (zA00) {
                                        int size = (messageReactionsCount == null || (immutableList = messageReactionsCount.A01) == null) ? 0 : immutableList.size();
                                        if (z2 || size <= i2) {
                                            float f2 = i2;
                                            int iMin = Math.min((int) Math.ceil(size / f2), 5);
                                            int iMin2 = Math.min((int) Math.ceil((size + 1) / f2), 5);
                                            ifj = new IFJ(iMin2, iMin2 == iMin + 1, 4);
                                        } else {
                                            ifj = new IFJ((DefaultConstructorMarker) null, 1, 2, 4, false);
                                        }
                                    } else {
                                        ifj = new IFJ((DefaultConstructorMarker) null, 0, 2, 4, false);
                                    }
                                    int i3 = ifj.A00;
                                    if (i3 > 0) {
                                        iCs9 = anonymousClass7352.A03.Cs9(resources) * i3;
                                        if (ifj.A01) {
                                            iCs9 += anonymousClass7352.A02.Cs9(resources);
                                        }
                                    } else {
                                        iCs9 = this.A01.Cs9(resources);
                                    }
                                    return iCs9 + iCs92;
                                }
                            }
                            return ((zA00 || this.A02.A01(interfaceC164647mX, i)) ? this.A00 : this.A01).Cs9(resources);
                        }
                    };
                case 36:
                    return ((TypingIndicatorComposerLifecycleImplementation) this.A01).A01.A00(67945);
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                    AbstractC272018e.A05(147961);
                    return new C176218Ko(AbstractC175878It.A01((View) this.A01, "DrawerContentPager"), (Context) this.A00);
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                    AbstractC272018e.A05(147923);
                    EffectBarView effectBarView = (EffectBarView) this.A01;
                    return new C176158Ke((Context) this.A00, effectBarView.A00, C8J1.A01(effectBarView));
                case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                    return new C8J4((Context) this.A00, (Looper) this.A01, false);
                case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                    DevXAgentCallConfig devXAgentCallConfig = (DevXAgentCallConfig) this.A00;
                    c51730OzX = (devXAgentCallConfig == null || (cameraProxy = devXAgentCallConfig.cameraProxy) == null) ? 0 : new C51730OzX(cameraProxy);
                    if (c51730OzX == 0) {
                        return AbstractC272018e.A05(66448);
                    }
                case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                    C02M.A05("OrcaRsysIntegration.initMailbox", 1991124037);
                    ((C8SS) this.A01).A0A.A00.get();
                    Mailbox mailboxA00 = C177218Ro.A00((FbUserSession) this.A00);
                    C02M.A00(1774639225);
                    return mailboxA00;
                case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                    return ((C30821Pt) AbstractC29061Hl.A05(((C8SS) this.A01).A07.A00.A00, (AnonymousClass473) this.A00, 16600)).A00().A02;
                case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                    AbstractC90674Kz abstractC90674Kz = ((C137966dE) this.A01).A01;
                    Float fValueOf = Float.valueOf(0.0f);
                    if (abstractC90674Kz != null && (c137996dH = (C137996dH) ((C2JG) this.A00).A00()) != null) {
                        C137986dG c137986dG = c137996dH.A00.A00;
                        AtomicInteger atomicInteger = C1Y5.A04;
                        atomicInteger.getAndIncrement();
                        c1ye = c137986dG.A01;
                        c1ye.A05("messaging.threadview.titlebar.customtitle.TitleBarCustomTitleInterfaceSpec", "provideInitialStateProps");
                        c186278pj = null;
                        if (C137986dG.A00(c137986dG)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04(AbstractC93724aA.A00(1347), "provideInitialStateProps");
                            try {
                                try {
                                    c186278pj = new C186278pj(new C45441zC(fValueOf));
                                } finally {
                                    C18P.A18(c1ye);
                                }
                            } catch (Exception e) {
                                throw e;
                            }
                        }
                        break;
                    }
                    return new C186278pj(new C45441zC(fValueOf));
                case 44:
                    C137966dE c137966dE = (C137966dE) this.A01;
                    AbstractC90674Kz abstractC90674Kz2 = c137966dE.A01;
                    if (abstractC90674Kz2 != null) {
                        return new C137996dH((C137976dF) C1Y5.A00("com_facebook_messaging_threadview_plugins_interfaces_titlebar_customtitle_TitleBarCustomTitleInterfaceSpec", "All", new Object[]{c137966dE.A00, abstractC90674Kz2, AbstractC480329m.A00((C479229a) this.A00)}));
                    }
                    return null;
                case 45:
                    C2JG c2jg2 = (C2JG) this.A01;
                    C138046dM c138046dM = (C138046dM) c2jg2.A00();
                    if (c138046dM != null) {
                        Object objA00 = ((C2JG) this.A00).A00();
                        C138036dL c138036dL = c138046dM.A00.A00;
                        AtomicInteger atomicInteger2 = C1Y5.A04;
                        atomicInteger2.getAndIncrement();
                        C1YE c1ye2 = c138036dL.A01;
                        c1ye2.A05("messaging.threadview.titlebar.profileimage.TitleBarProfileImageInterfaceSpec", "onAttached");
                        try {
                            if (C138036dL.A00(c138036dL)) {
                                atomicInteger2.getAndIncrement();
                                c1ye2.A04(AbstractC93724aA.A00(174), "onAttached");
                                try {
                                    try {
                                        C24750yX.A0G(objA00, 0);
                                        throw AnonymousClass001.A0R("threadViewSurface");
                                    } catch (Exception e2) {
                                        throw e2;
                                    }
                                } finally {
                                    C18P.A18(c1ye2);
                                }
                            }
                        } finally {
                            c1ye2.A00();
                        }
                    }
                    return new C2JO(new C22371AkX(35, this.A00, c2jg2));
                case 46:
                    C138046dM c138046dM2 = (C138046dM) this.A00;
                    if (c138046dM2 != null) {
                        C138036dL c138036dL2 = c138046dM2.A00.A00;
                        AtomicInteger atomicInteger3 = C1Y5.A04;
                        atomicInteger3.getAndIncrement();
                        c1ye = c138036dL2.A01;
                        c1ye.A05("messaging.threadview.titlebar.profileimage.TitleBarProfileImageInterfaceSpec", "provideInitialStateProps");
                        c51730OzX = 0;
                        if (C138036dL.A00(c138036dL2)) {
                            atomicInteger3.getAndIncrement();
                            c1ye.A04(AbstractC93724aA.A00(174), "provideInitialStateProps");
                            try {
                                try {
                                    Float fValueOf2 = Float.valueOf(0.0f);
                                    C45441zC c45441zC = new C45441zC(fValueOf2);
                                    C45441zC c45441zC2 = new C45441zC(fValueOf2);
                                    Float fValueOf3 = Float.valueOf(1.0f);
                                    C186358pr c186358pr = new C186358pr(c45441zC, c45441zC2, new C45441zC(fValueOf3), new C45441zC(fValueOf3), new C45441zC(fValueOf2), new C45441zC(fValueOf3), new C138056dN());
                                    C18P.A18(c1ye);
                                    c51730OzX = c186358pr;
                                } catch (Exception e3) {
                                    throw e3;
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        break;
                    }
                    Float fValueOf4 = Float.valueOf(0.0f);
                    C45441zC c45441zC3 = new C45441zC(fValueOf4);
                    C45441zC c45441zC4 = new C45441zC(fValueOf4);
                    Float fValueOf5 = Float.valueOf(1.0f);
                    return new C186358pr(c45441zC3, c45441zC4, new C45441zC(fValueOf5), new C45441zC(fValueOf5), new C45441zC(fValueOf4), new C45441zC(fValueOf5), new C138056dN());
                case 47:
                    C273318u.A05((Context) this.A00, 67970);
                    return new C183408k9(((C8V5) this.A01).A00);
                case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                    NotesAnimatedEmoji notesAnimatedEmoji = (NotesAnimatedEmoji) this.A00;
                    C123705s5 c123705s5 = (C123705s5) this.A01;
                    return notesAnimatedEmoji.A01(c123705s5.A02, c123705s5.A05, null);
                default:
                    C127235z4 c127235z4 = (C127235z4) this.A01;
                    C479229a c479229a2 = (C479229a) this.A00;
                    CharSequence charSequence = c127235z4.A03;
                    float f2 = c127235z4.A00;
                    Typeface typeface = c127235z4.A01;
                    TextPaint textPaint = new TextPaint(1);
                    textPaint.setTypeface(typeface);
                    textPaint.setTextSize(C2H6.A00(c479229a2.BAl(), Float.floatToRawIntBits(f2) | 9221683186994511872L));
                    return Integer.valueOf(((int) Math.ceil(textPaint.measureText(charSequence, 0, charSequence.length()))) + 4);
            }
        } finally {
            c1ye.A00();
        }
    }
}

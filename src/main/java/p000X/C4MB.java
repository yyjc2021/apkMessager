package p000X;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import com.crossapp.reliablemedia.ReliableMediaMonitor;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.jniexecutors.AndroidAsyncExecutorFactory;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.inbox.units.InboxTrackableItem;
import com.facebook.messaging.rtc.incall.activity.InCallActivity;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.tigon.TigonXplatService;
import com.facebook.tigon.iface.TigonServiceHolder;
import com.facebook.tigon.nativeservice.NativeTigonServiceHolder;
import com.facebook.tigon.nativeservice.common.NativePlatformContextHolder;
import com.facebook.tigon.reliablemedia.FBReliableMediaMonitor;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.4MB */
/* loaded from: classes3.dex */
public final class C4MB extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f342$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4MB(Object obj, int i) {
        super(0);
        this.f342$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x031a: RETURN (r4 I:java.lang.Object), block:B:188:0x031a */
    /* JADX WARN: Removed duplicated region for block: B:164:0x022d  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() throws IllegalAccessException, NoSuchMethodException, InstantiationException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Object obj;
        AnonymousClass456 anonymousClass456;
        C2AW c2aw;
        boolean zAc4;
        String strBGH;
        try {
            switch (this.f342$t) {
                case 0:
                    zAc4 = true;
                    break;
                case 1:
                    Constructor<?> constructor = Class.forName("com.facebook.imagepipeline.memory.AshmemMemoryChunkPool").getConstructor(AnonymousClass456.class, C2AW.class, InterfaceC876946j.class);
                    C2B4 c2b4 = ((C4E1) this.A00).A01;
                    Object objNewInstance = constructor.newInstance(c2b4.A02, c2b4.A05, c2b4.A08);
                    C24750yX.A0K(objNewInstance, "null cannot be cast to non-null type com.facebook.imagepipeline.memory.MemoryChunkPool");
                    return objNewInstance;
                case 2:
                    C2B4 c2b42 = ((C4E1) this.A00).A01;
                    String str = c2b42.A0A;
                    switch (str.hashCode()) {
                        case -1868884870:
                            if (str.equals("legacy_default_params")) {
                                anonymousClass456 = c2b42.A02;
                                c2aw = new C2AW(C2B9.A00, 0, -1);
                            } else {
                                anonymousClass456 = c2b42.A02;
                                c2aw = c2b42.A03;
                            }
                            InterfaceC876946j interfaceC876946j = c2b42.A07;
                            C24750yX.A0F(anonymousClass456);
                            C24750yX.A0F(c2aw);
                            C24750yX.A0F(interfaceC876946j);
                            C32P c32p = new C32P(anonymousClass456, c2aw, interfaceC876946j);
                            c32p.A01.CmS(c32p);
                            return c32p;
                        case -404562712:
                            if (str.equals("experimental")) {
                                return new C54409R4l(C2BA.A00(), c2b42.A01, c2b42.A00);
                            }
                            anonymousClass456 = c2b42.A02;
                            c2aw = c2b42.A03;
                            InterfaceC876946j interfaceC876946j2 = c2b42.A07;
                            C24750yX.A0F(anonymousClass456);
                            C24750yX.A0F(c2aw);
                            C24750yX.A0F(interfaceC876946j2);
                            C32P c32p2 = new C32P(anonymousClass456, c2aw, interfaceC876946j2);
                            c32p2.A01.CmS(c32p2);
                            return c32p2;
                        case -402149703:
                            if (str.equals("dummy_with_tracking")) {
                                return new InterfaceC88494Ak() { // from class: X.3Qu
                                    public final Set A00;

                                    {
                                        Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
                                        C24750yX.A0C(setNewSetFromMap);
                                        this.A00 = setNewSetFromMap;
                                    }

                                    @Override // p000X.C4F3, p000X.C4AP
                                    public /* bridge */ /* synthetic */ void Cml(Object obj2) {
                                        Bitmap bitmap = (Bitmap) obj2;
                                        C24750yX.A0G(bitmap, 0);
                                        this.A00.remove(bitmap);
                                        bitmap.recycle();
                                    }

                                    @Override // p000X.C4EC
                                    public void DG0(C4K0 c4k0) {
                                    }

                                    @Override // p000X.C4F3
                                    public /* bridge */ /* synthetic */ Object get(int i) {
                                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(1, (int) Math.ceil(i / 2.0d), Bitmap.Config.RGB_565);
                                        C24750yX.A0C(bitmapCreateBitmap);
                                        this.A00.add(bitmapCreateBitmap);
                                        return bitmapCreateBitmap;
                                    }
                                };
                            }
                            anonymousClass456 = c2b42.A02;
                            c2aw = c2b42.A03;
                            InterfaceC876946j interfaceC876946j22 = c2b42.A07;
                            C24750yX.A0F(anonymousClass456);
                            C24750yX.A0F(c2aw);
                            C24750yX.A0F(interfaceC876946j22);
                            C32P c32p22 = new C32P(anonymousClass456, c2aw, interfaceC876946j22);
                            c32p22.A01.CmS(c32p22);
                            return c32p22;
                        case 95945896:
                            if (str.equals("dummy")) {
                                return new C48922Ds();
                            }
                            anonymousClass456 = c2b42.A02;
                            c2aw = c2b42.A03;
                            InterfaceC876946j interfaceC876946j222 = c2b42.A07;
                            C24750yX.A0F(anonymousClass456);
                            C24750yX.A0F(c2aw);
                            C24750yX.A0F(interfaceC876946j222);
                            C32P c32p222 = new C32P(anonymousClass456, c2aw, interfaceC876946j222);
                            c32p222.A01.CmS(c32p222);
                            return c32p222;
                    }
                case 3:
                    Constructor<?> constructor2 = Class.forName("com.facebook.imagepipeline.memory.BufferMemoryChunkPool").getConstructor(AnonymousClass456.class, C2AW.class, InterfaceC876946j.class);
                    C2B4 c2b43 = ((C4E1) this.A00).A01;
                    Object objNewInstance2 = constructor2.newInstance(c2b43.A02, c2b43.A05, c2b43.A08);
                    C24750yX.A0K(objNewInstance2, "null cannot be cast to non-null type com.facebook.imagepipeline.memory.MemoryChunkPool");
                    return objNewInstance2;
                case 4:
                    C2B4 c2b44 = ((C4E1) this.A00).A01;
                    return new C2EA(c2b44.A02, c2b44.A04);
                case 5:
                    Constructor<?> constructor3 = Class.forName("com.facebook.imagepipeline.memory.NativeMemoryChunkPool").getConstructor(AnonymousClass456.class, C2AW.class, InterfaceC876946j.class);
                    C2B4 c2b45 = ((C4E1) this.A00).A01;
                    Object objNewInstance3 = constructor3.newInstance(c2b45.A02, c2b45.A05, c2b45.A08);
                    C24750yX.A0K(objNewInstance3, "null cannot be cast to non-null type com.facebook.imagepipeline.memory.MemoryChunkPool");
                    return objNewInstance3;
                case 6:
                    return new C2EF((C2DU) ((C4E1) this.A00).A07.getValue());
                case 7:
                    C2B4 c2b46 = ((C4E1) this.A00).A01;
                    return new C54388R3n(c2b46.A02, c2b46.A04);
                case 8:
                    C2B4 c2b47 = ((C4E1) this.A00).A01;
                    return new C2DU(c2b47.A02, c2b47.A06, c2b47.A09);
                case 9:
                    Context context = (Context) this.A00;
                    C41701s8 c41701s8 = AbstractC41691s7.A01;
                    Configuration configuration = context.getResources().getConfiguration();
                    C24750yX.A0C(configuration);
                    final C41731sB c41731sB = new C41731sB(context, c41701s8.A00(configuration));
                    return new Object(c41731sB) { // from class: X.4Tw
                        public final C41731sB A00;

                        {
                            this.A00 = c41731sB;
                        }
                    };
                case 10:
                    return new C91274Nw(new C76933hh((C0RO) this.A00));
                case 11:
                    return new C76943hi(new C76933hh((C0RO) this.A00));
                case 12:
                    return new C53970Qk7((C2F5) ((C4LK) this.A00).A00.A00.get());
                case 13:
                    C81143pl c81143pl = (C81143pl) this.A00;
                    final C118445hi c118445hi = (C118445hi) C273418w.A0D(c81143pl.A04);
                    long jA00 = C273418w.A00(c81143pl.A03);
                    long millis = TimeUnit.DAYS.toMillis(1L);
                    C273418w.A0G(c81143pl.A05);
                    final InterfaceExecutorC879147r interfaceExecutorC879147rARm = c118445hi.mMailboxApiHandleMetaProvider.ARm(0);
                    MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
                    C18P.A1A(mailboxFutureImpl, interfaceExecutorC879147rARm, new Ns6(1, jA00 - (millis * C1XP.A00(c81143pl.A02)), c118445hi, new AbstractC89134Dp(interfaceExecutorC879147rARm) { // from class: X.5q2
                        @Override // p000X.AbstractC89134Dp
                        public C4AO A00() {
                            C118445hi c118445hi2 = c118445hi;
                            MailboxFeature mailboxFeature = MailboxFeature.$redex_init_class;
                            InterfaceExecutorC879147r interfaceExecutorC879147rARm2 = c118445hi2.mMailboxApiHandleMetaProvider.ARm(0);
                            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm2);
                            if (!interfaceExecutorC879147rARm2.CtE(new C44867L9g(0, this, c118445hi2, mailboxFutureImplA04))) {
                                mailboxFutureImplA04.cancel(false);
                            }
                            return mailboxFutureImplA04;
                        }
                    }, mailboxFutureImpl), false);
                    return mailboxFutureImpl;
                case 14:
                    C29I c29i = new C29I();
                    ((AbstractC877946x) this.A00).A02(c29i);
                    return new InboxTrackableItem(c29i);
                case 15:
                    return new C4VI((ScheduledExecutorService) C273418w.A0D(((C83323tg) this.A00).A0D), C18N.A0B(C1CO.A08(), 36602647599585664L));
                case 16:
                    InCallActivity inCallActivity = (InCallActivity) this.A00;
                    FbUserSession fbUserSessionBMU = inCallActivity.A01;
                    if (fbUserSessionBMU == null) {
                        fbUserSessionBMU = inCallActivity.BMU();
                    }
                    return AbstractC29061Hl.A06(fbUserSessionBMU, 68173);
                case 17:
                    InCallActivity inCallActivity2 = (InCallActivity) this.A00;
                    FbUserSession fbUserSessionBMU2 = inCallActivity2.A01;
                    if (fbUserSessionBMU2 == null) {
                        fbUserSessionBMU2 = inCallActivity2.BMU();
                    }
                    return new C8GB(inCallActivity2, fbUserSessionBMU2, new C22603AoM(inCallActivity2, 45));
                case 18:
                    InCallActivity inCallActivity3 = (InCallActivity) this.A00;
                    if (inCallActivity3.A08 != null) {
                        return new C8JE(inCallActivity3);
                    }
                    throw AnonymousClass001.A0O();
                case 19:
                    ((InterfaceC93384Yy) this.A00).Buc();
                    return C0Es.A00;
                case 20:
                    zAc4 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36319128219368397L);
                    break;
                default:
                    C81263pz c81263pz = ReliableMediaMonitor.Companion;
                    C81273q0 c81273q0 = NativeTigonServiceHolder.Companion;
                    NativeTigonServiceHolder nativeTigonServiceHolder = new NativeTigonServiceHolder((TigonServiceHolder) C272118f.A01(65927), (NativePlatformContextHolder) C272118f.A01(68476));
                    TigonXplatService tigonXplatService = (TigonXplatService) C272118f.A01(65859);
                    AndroidAsyncExecutorFactory androidAsyncExecutorFactory = (AndroidAsyncExecutorFactory) C272118f.A01(65786);
                    FBReliableMediaMonitor fBReliableMediaMonitor = (FBReliableMediaMonitor) this.A00;
                    C0M4 c0m4 = fBReliableMediaMonitor.A01.A00;
                    c0m4.get();
                    c0m4.get();
                    String strA0b = AbstractC10760Rg.A0b("256002347743983", "374e60f8b9bb6b8cbb30f78030438895", '|');
                    C0M4 c0m42 = fBReliableMediaMonitor.A04.A00;
                    c0m42.get();
                    Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                    C24750yX.A0C(contextA00);
                    String str2 = "";
                    if (C16320gt.A01(contextA00).A8A && (strBGH = C273418w.A0B(((C1E2) AbstractC272018e.A05(67710)).A00).BGH(C1E9.A0X)) != null) {
                        str2 = strBGH;
                    }
                    c0m42.get();
                    Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                    C24750yX.A0C(contextA002);
                    String str3 = C16320gt.A01(contextA002).A2z;
                    if (str3 != null) {
                        return new ReliableMediaMonitor(nativeTigonServiceHolder, tigonXplatService, androidAsyncExecutorFactory, "graph.facebook.com", "facebook_prod_v2", strA0b, str2, str3, new C50888OgQ(fBReliableMediaMonitor, 29));
                    }
                    C16390h0.A00(str3);
                    throw C0RU.createAndThrow();
            }
            return Boolean.valueOf(zAc4);
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused) {
            return obj;
        }
    }
}

package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.analytics.ttrc.surface.msys.event.MsysBootstrap;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messenger.msys.provider.MessengerPerUserMsysMailbox;
import com.facebook.messenger.platform_logger.mplsyncmonitor.MPLSyncMonitor;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mca.MailboxObservableImpl;
import com.facebook.msys.mci.CQLResultSet;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.orcaslim.mca.MailboxOrcaSlimJNI;
import com.facebook.simplejni.NativeHolder;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: X.8rK */
/* loaded from: classes5.dex */
public final class C187178rK implements MailboxCallback {

    /* renamed from: $t */
    public final int f476$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    @NeverInline
    public C187178rK(int i, Object obj, Object obj2, Object obj3) {
        this.f476$t = i;
        this.A00 = obj3;
        this.A01 = obj;
        this.A02 = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.AbstractCollection, java.util.ArrayList] */
    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Function1 function1;
        Object arrayList;
        Uri uriA04;
        String string;
        String string2;
        ArrayList arrayList2;
        NativeHolder nativeHolder;
        int i;
        switch (this.f476$t) {
            case 0:
                ECS ecs = (ECS) ((MailboxNullable) obj).value;
                if (ecs != null) {
                    FbUserSession fbUserSession = (FbUserSession) this.A01;
                    function1 = (Function1) this.A00;
                    Map map = (Map) this.A02;
                    boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343209363384022L);
                    String str = ((FbUserSessionImpl) fbUserSession).A02;
                    if (zAc4) {
                        int count = ecs.mResultSet.getCount();
                        for (int i2 = 0; i2 < count; i2++) {
                            String string3 = ecs.mResultSet.getString(i2, 2);
                            if (string3 != null) {
                                try {
                                    C9HM c9hm = new C9HM(str, Long.parseLong(string3));
                                    C189428w8 c189428w8 = C189428w8.A00;
                                    if (!c189428w8.A02(c9hm)) {
                                        boolean zAreEqual = C24750yX.areEqual(ecs.mResultSet.getNullableBoolean(i2, 20), true);
                                        String string4 = ecs.mResultSet.getString(i2, 0);
                                        Long lA0g = string4 != null ? AbstractC18180ln.A0g(string4) : null;
                                        String string5 = ecs.mResultSet.getString(i2, 10);
                                        int integer = ecs.mResultSet.getInteger(i2, 3);
                                        String string6 = ecs.mResultSet.getString(i2, 11);
                                        C51763P0z c51763P0zA00 = AbstractC53009Pxm.A00(ecs.mResultSet.getNullableInteger(i2, 21), lA0g, ecs.mResultSet.getNullableLong(i2, 19), ecs.mResultSet.getNullableLong(i2, 15), ecs.mResultSet.getNullableLong(i2, 17), string5, string6, ecs.mResultSet.getString(i2, 12), ecs.mResultSet.getString(i2, 14), ecs.mResultSet.getString(i2, 16), ecs.mResultSet.getString(i2, 18), ecs.mResultSet.getString(i2, 4), integer, zAreEqual, C24750yX.areEqual(ecs.mResultSet.getNullableBoolean(i2, 13), true));
                                        if (c51763P0zA00 != null) {
                                            c189428w8.A01(c9hm, c51763P0zA00);
                                        }
                                    }
                                } catch (NumberFormatException unused) {
                                }
                            }
                        }
                    }
                    if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72341079061109227L)) {
                        int count2 = ecs.mResultSet.getCount();
                        for (int i3 = 0; i3 < count2; i3++) {
                            try {
                                if (ecs.mResultSet.getInteger(i3, 3) == 4 && (string2 = ecs.mResultSet.getString(i3, 24)) != null) {
                                    C123075qq c123075qq = (C123075qq) C272118f.A01(68528);
                                    String string7 = ecs.mResultSet.getString(i3, 8);
                                    if (string7 != null) {
                                        String string8 = ecs.mResultSet.getString(i3, 2);
                                        C24750yX.A0C(string8);
                                        String string9 = c123075qq.A01(C0RG.A0C, string7, null, Long.parseLong(string8)).toString();
                                        C24750yX.A0C(string9);
                                        if (!AbstractC18130li.A0Q(string9)) {
                                            ((C189208vl) C272118f.A01(69570)).A02(PlayerOrigin.A0Y, EnumC51004OiO.A0R, C88d.A0C, EnumC189278vs.A19, string2, string9, "", "stax_thread_video_message_view_groot", false, true);
                                        }
                                    }
                                }
                            } catch (Exception unused2) {
                            }
                        }
                    }
                    C123075qq c123075qq2 = (C123075qq) C272118f.A01(68528);
                    C066307b c066307bA09 = AbstractC066207a.A09(0, ecs.mResultSet.getCount());
                    arrayList = new ArrayList();
                    Iterator it = c066307bA09.iterator();
                    while (it.hasNext()) {
                        int iA00 = ((AbstractC09700Me) it).A00();
                        String string10 = ecs.mResultSet.getString(iA00, 5);
                        CQLResultSet cQLResultSet = ecs.mResultSet;
                        if (string10 != null) {
                            String string11 = cQLResultSet.getString(iA00, 2);
                            C24750yX.A0C(string11);
                            uriA04 = c123075qq2.A01(C0RG.A01, string10, ecs.mResultSet.getString(iA00, 8), Long.parseLong(string11));
                        } else {
                            String string12 = cQLResultSet.getString(iA00, 9);
                            uriA04 = null;
                            if (string12 != null) {
                                try {
                                    uriA04 = C0C4.A04(string12);
                                } catch (SecurityException | UnsupportedOperationException unused3) {
                                }
                            }
                        }
                        ThreadKey threadKey = (ThreadKey) map.get(Long.valueOf(ecs.mResultSet.getLong(iA00, 23)));
                        long jA00 = uriA04 != null ? C66I.A00(uriA04) : -1L;
                        if (threadKey != null && jA00 != -1) {
                            C149496xo c149496xo = new C149496xo(fbUserSession, threadKey);
                            C130776Dg c130776Dg = new C130776Dg();
                            c130776Dg.A00(ecs.mResultSet.getString(iA00, 2));
                            c130776Dg.A0K = AbstractC130786Dh.A00(ecs.mResultSet.getString(iA00, 4));
                            if (uriA04 == null || (string = uriA04.toString()) == null) {
                                string = "";
                            }
                            c130776Dg.A0H = string;
                            c130776Dg.A00 = ecs.mResultSet.getInteger(iA00, 22);
                            c149496xo.Bj8(Long.valueOf(jA00), ecs.mResultSet.getNullableLong(iA00, 1), new Photo(c130776Dg), ecs.mResultSet.getString(iA00, 0), false, false);
                        }
                        if (uriA04 != null) {
                            arrayList.add(uriA04);
                        }
                    }
                } else {
                    function1 = (Function1) this.A00;
                    arrayList = C17700kr.A00;
                }
                function1.invoke(arrayList);
                return;
            case 1:
                Mailbox mailbox = (Mailbox) obj;
                C02M.A05("MessengerMsysMailbox.initMailboxWithCallbackImpl.onCompletion", -121812535);
                MessengerPerUserMsysMailbox messengerPerUserMsysMailbox = (MessengerPerUserMsysMailbox) this.A00;
                C30341Nf c30341Nf = (C30341Nf) messengerPerUserMsysMailbox.A07.get();
                FbUserSession fbUserSession2 = messengerPerUserMsysMailbox.A00;
                if (c30341Nf.A0F(fbUserSession2) && ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A02)).Ac4(36313287064755160L)) {
                    new Thread(new RunnableC21524AQa(this), "WaMsysInit").start();
                }
                ((C2UB) messengerPerUserMsysMailbox.A04.get()).A03(fbUserSession2);
                if (mailbox == null) {
                    C1RM.A00(mailbox);
                    throw C0RU.createAndThrow();
                }
                ((MailboxCallback) this.A01).onCompletion(mailbox);
                synchronized (messengerPerUserMsysMailbox) {
                    List list = messengerPerUserMsysMailbox.A0A;
                    arrayList2 = new ArrayList(list);
                    list.clear();
                }
                C18960nH.A0O("com.facebook.messenger.msys.provider.MessengerPerUserMsysMailbox", "%d callsite(s) from runWithMailboxSerialized() are going to be called", Integer.valueOf(arrayList2.size()));
                int size = arrayList2.size();
                for (int i4 = 0; i4 < size; i4++) {
                    ((MailboxCallback) arrayList2.get(i4)).onCompletion(mailbox);
                }
                C1WL c1wl = (C1WL) messengerPerUserMsysMailbox.A02.get();
                C24750yX.A0G(fbUserSession2, 0);
                C0M4 c0m4 = c1wl.A00.A00;
                ((AbstractC63092tJ) c0m4.get()).A0I("mailbox_complete");
                ((C1SL) ((C1P0) c0m4.get()).A08.A00.get()).A02("msys_mailbox_complete");
                C0M4 c0m42 = c1wl.A07.A00;
                ((AbstractC63092tJ) c0m42.get()).A0I("mailbox_complete");
                C31551Vi c31551Vi = (C31551Vi) c0m42.get();
                c31551Vi.A0X(AbstractC10760Rg.A0Z("msys_mailbox_complete", "_mqtt_state"), c31551Vi.A02);
                ((AbstractC63092tJ) c1wl.A04.A00.get()).A0I("mailbox_complete");
                synchronized (MPLSyncMonitor.class) {
                    MPLSyncMonitor.mailbox = mailbox;
                    MPLSyncMonitor.isFirstSyncInitiated = false;
                }
                C31431Ss c31431Ss = (C31431Ss) messengerPerUserMsysMailbox.A03.get();
                synchronized (c31431Ss) {
                    C31501Sz c31501Sz = (C31501Sz) c31431Ss.A04.A00.get();
                    if (c31501Sz.A04) {
                        C31501Sz.A00(c31501Sz).markerPoint(729356554, "msys_bootstrap_end");
                    }
                    C1T0 c1t0 = (C1T0) c31431Ss.A05.A00.get();
                    C1T0.A01(c1t0, new C2r6(c1t0, 30));
                    C1WD c1wd = (C1WD) c31431Ss.A0B.A00.get();
                    AbstractC22375Akb.A01(c1wd, new C22396Akw(c1wd, 1));
                }
                C1ON.A00().Cjl(new MsysBootstrap("msys_bootstrap", "_end"));
                C02M.A00(-484506960);
                return;
            case 2:
                nativeHolder = ((AbstractC89134Dp) this.A02).A00;
                i = 6;
                break;
            case 3:
                nativeHolder = ((AbstractC89134Dp) this.A02).A00;
                i = 4;
                break;
            case 4:
                nativeHolder = ((AbstractC89134Dp) this.A02).A00;
                i = 5;
                break;
            default:
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, (MailboxFutureImpl) this.A01, new MailboxNullable(null), 0, 0, null, (PrivacyContext) this.A02, "MCAMailboxSafetyInterventions", "ActiveSafetyInterventions", new C187168rJ(this, 12));
                return;
        }
        MailboxOrcaSlimJNI.dispatchVOO(i, obj, nativeHolder);
        ((MailboxObservableImpl) this.A01).setResult(null);
    }
}

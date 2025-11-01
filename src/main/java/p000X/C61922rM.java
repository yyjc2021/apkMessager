package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.msys.mca.Mailbox;
import kotlin.jvm.functions.Function0;

/* renamed from: X.2rM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C61922rM extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f124$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C61922rM(int i, Object obj, Object obj2, Object obj3) {
        super(0);
        this.f124$t = i;
        this.A00 = obj;
        this.A01 = obj2;
        this.A02 = obj3;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.f124$t) {
            case 0:
                EnumC35341fo enumC35341fo = (EnumC35341fo) this.A01;
                C24750yX.A0G(enumC35341fo, 0);
                String str = AbstractC35361fq.A00(enumC35341fo).inboxImpressionTrackListenerRegistry;
                if (str != null) {
                    return new C23U((C23S) C1Y5.A00("com_facebook_messaging_inbox_plugins_interfaces_impressiontracker_InboxImpressionTrackListenerInterfaceSpec", str, new Object[]{this.A00, ((C44771xv) this.A02).A02}));
                }
                return null;
            case 1:
                C2XF.A00((FbUserSession) this.A00, (C2XF) this.A02, (Mailbox) this.A01);
                break;
            case 2:
                final Context context = (Context) this.A00;
                final FbUserSession fbUserSession = (FbUserSession) this.A01;
                final EnumC35341fo enumC35341fo2 = (EnumC35341fo) this.A02;
                return new AnonymousClass499(context, fbUserSession, enumC35341fo2) { // from class: X.2Uw
                    public final C0K4 A00;
                    public final AnonymousClass289 A01;

                    {
                        C24750yX.A0G(context, 1);
                        C24750yX.A0G(fbUserSession, 2);
                        C24750yX.A0G(enumC35341fo2, 3);
                        this.A00 = AnonymousClass016.A01(new C61922rM(7, context, fbUserSession, enumC35341fo2));
                        this.A01 = C2Ux.A03;
                    }

                    @Override // p000X.AnonymousClass499
                    public AnonymousClass289 Auy() {
                        return this.A01;
                    }

                    @Override // p000X.AnonymousClass499
                    public /* bridge */ /* synthetic */ C4BY B07(ThreadSummary threadSummary) {
                        boolean z;
                        Integer num;
                        C24750yX.A0G(threadSummary, 0);
                        C0K4 c0k4 = this.A00;
                        Object value = ((C2V8) c0k4.getValue()).A00.getValue();
                        C24750yX.A0C(value);
                        C0Kf c0Kf = C2TA.A01;
                        CharSequence charSequenceBJq = ((C2VB) value).A00.A00.BJq(c0Kf, threadSummary);
                        if (charSequenceBJq != null) {
                            Object value2 = ((C2V8) c0k4.getValue()).A00.getValue();
                            C24750yX.A0C(value2);
                            C78553kt c78553ktBJr = ((C2VB) value2).A00.A00.BJr(c0Kf, threadSummary);
                            if (c78553ktBJr != null) {
                                z = c78553ktBJr.A01;
                                num = c78553ktBJr.A00;
                            } else {
                                z = false;
                                num = null;
                            }
                            boolean z2 = num == C0RG.A01;
                            if (!AbstractC18130li.A0Q(charSequenceBJq)) {
                                return new C2Ux(charSequenceBJq, z, z2);
                            }
                        }
                        return null;
                    }
                };
            case 3:
                C3Jk c3Jk = new C3Jk(new C2YD(), new C2YW());
                Object obj = this.A02;
                Object obj2 = this.A01;
                Object obj3 = this.A00;
                c3Jk.A01(new C22667ApT(28, obj2, obj, obj3));
                new ED7(2, obj3, obj).invoke(c3Jk.A00);
                return c3Jk.A00();
            case 4:
                EnumC35341fo enumC35341fo3 = (EnumC35341fo) this.A02;
                C24750yX.A0G(enumC35341fo3, 0);
                String str2 = AbstractC35361fq.A00(enumC35341fo3).threadMetadataProviderRegistry;
                if (str2 != null) {
                    return new C2UN((C2UL) C1Y5.A00("com_facebook_messaging_threadlist_plugins_interfaces_threadmetadataprovider_ThreadMetadataProviderInterfaceSpec", str2, new Object[]{this.A00, this.A01, enumC35341fo3}));
                }
                throw AnonymousClass001.A0M(" does not yet support this plugin interface.", C18P.A0q(enumC35341fo3));
            case 5:
                EnumC35341fo enumC35341fo4 = (EnumC35341fo) this.A02;
                C24750yX.A0G(enumC35341fo4, 0);
                String str3 = AbstractC35361fq.A00(enumC35341fo4).threadNameRegistry;
                if (str3 != null) {
                    return new C2T9((C2T7) C1Y5.A00("com_facebook_messaging_threadlist_plugins_interfaces_threadname_ThreadNameInterfaceSpec", str3, new Object[]{this.A00, this.A01}));
                }
                throw AnonymousClass001.A0M(" does not yet support this plugin interface.", C18P.A0q(enumC35341fo4));
            case 6:
                EnumC35341fo enumC35341fo5 = (EnumC35341fo) this.A02;
                C24750yX.A0G(enumC35341fo5, 0);
                String str4 = AbstractC35361fq.A00(enumC35341fo5).threadSnippetRegistry;
                if (str4 != null) {
                    return new C52382Tv((C52362Tt) C1Y5.A00("com_facebook_messaging_threadlist_plugins_interfaces_threadsnippet_ThreadSnippetInterfaceSpec", str4, new Object[]{this.A00, this.A01}));
                }
                throw AnonymousClass001.A0M(" does not yet support this plugin interface.", C18P.A0q(enumC35341fo5));
            case 7:
                return new C2V8((Context) this.A00, (FbUserSession) this.A01, (EnumC35341fo) this.A02);
            case 8:
                EnumC35341fo enumC35341fo6 = (EnumC35341fo) this.A02;
                C24750yX.A0G(enumC35341fo6, 0);
                String str5 = AbstractC35361fq.A00(enumC35341fo6).threadTimestampRegistry;
                if (str5 != null) {
                    return new C2VB((C2V9) C1Y5.A00("com_facebook_messaging_threadlist_plugins_interfaces_threadtimestamp_ThreadTimestampInterfaceSpec", str5, new Object[]{this.A00, this.A01}));
                }
                throw AnonymousClass001.A0M(" does not yet support this plugin interface.", C18P.A0q(enumC35341fo6));
            default:
                C43341vO c43341vO = (C43341vO) this.A02;
                c43341vO.A05.remove(this.A01);
                C43341vO.A00((FbUserSession) this.A00, c43341vO);
                break;
        }
        return C0Es.A00;
    }
}

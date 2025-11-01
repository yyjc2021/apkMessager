package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.util.concurrent.SettableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes6.dex */
public final class DT0 implements MailboxCallback {

    /* renamed from: $t */
    public final int f1330$t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    @NeverInline
    public DT0(int i, long j, Object obj, Object obj2, Object obj3) {
        this.f1330$t = i;
        this.A00 = j;
        this.A01 = obj3;
        this.A03 = obj2;
        this.A02 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00cc  */
    @Override // com.facebook.msys.mca.MailboxCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Boolean boolValueOf;
        boolean z;
        switch (this.f1330$t) {
            case 0:
                ECS ecsA0e = AbstractC22352AkD.A0e(obj);
                if (ecsA0e != null && C18N.A04(ecsA0e) > 0 && AbstractC22358AkJ.A0A(ecsA0e, 0) >= this.A00) {
                    ((E7G) this.A01).Bwd(AbstractC22357AkI.A01(ecsA0e, 0));
                    C8WE c8we = (C8WE) this.A03;
                    AnonymousClass473 anonymousClass473 = (AnonymousClass473) this.A02;
                    InterfaceC76223ei interfaceC76223ei = c8we.A00;
                    if (interfaceC76223ei != null) {
                        ((C23K) C1C7.A02(null, anonymousClass473, 66145)).A01(interfaceC76223ei);
                        c8we.A00 = null;
                        break;
                    }
                }
                break;
            case 1:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                Object obj2 = mailboxNullable.value;
                if (obj2 != null && C18N.A04((ECS) obj2) != 0) {
                    ECS ecs = (ECS) mailboxNullable.value;
                    if (ecs != null) {
                        C150636zf c150636zf = (C150636zf) this.A03;
                        ThreadKey threadKey = (ThreadKey) this.A02;
                        Object obj3 = this.A01;
                        long j = this.A00;
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        Iterator it = AbstractC22359AkK.A14(ecs).iterator();
                        while (it.hasNext()) {
                            int iA03 = AbstractC22352AkD.A03(it);
                            SettableFuture settableFutureA0f = C18N.A0f();
                            if (ecs.mResultSet.getInteger(iA03, 2) != 7 && ecs.mResultSet.getInteger(iA03, 2) != 11) {
                                z = true;
                            } else if (threadKey == null) {
                                z = false;
                            } else {
                                settableFutureA0f = C18N.A0f();
                                if (threadKey.A15()) {
                                    ((C112715Pz) AbstractC29061Hl.A06(c150636zf.A00, 66406)).A00(new DT3(iA03, 2, settableFutureA0f, c150636zf, ecs), threadKey.A0x());
                                    arrayListA0t.add(settableFutureA0f);
                                } else {
                                    if (c150636zf.A04) {
                                        Long nullableLong = ecs.mResultSet.getNullableLong(iA03, 81);
                                        long jA0w = threadKey.A0w();
                                        if (nullableLong != null) {
                                            boolean z2 = nullableLong.longValue() == jA0w;
                                            boolValueOf = Boolean.valueOf(z2);
                                            settableFutureA0f.set(boolValueOf);
                                        }
                                    }
                                    arrayListA0t.add(settableFutureA0f);
                                }
                            }
                            boolValueOf = Boolean.valueOf(z);
                            settableFutureA0f.set(boolValueOf);
                            arrayListA0t.add(settableFutureA0f);
                        }
                        C273418w.A0J(c150636zf.A02, new C28522DcC(2, j, c150636zf, ecs, obj3), C1E6.A01(arrayListA0t));
                        break;
                    }
                } else {
                    AbstractC62992t9 abstractC62992t9 = (AbstractC62992t9) this.A01;
                    C56772gW c56772gW = new C56772gW();
                    c56772gW.A0S = -1L;
                    abstractC62992t9.set(new BTS(new ThreadThemeInfo(c56772gW), C18N.A0c()));
                    break;
                }
                break;
            default:
                if (!AnonymousClass001.A1U(obj)) {
                    ((InterfaceC22145AgV) this.A01).C5N();
                    break;
                } else {
                    C8AQ c8aq = (C8AQ) this.A03;
                    AnonymousClass473 anonymousClass4732 = (AnonymousClass473) this.A02;
                    long j2 = this.A00;
                    Object obj4 = this.A01;
                    MailboxFeature mailboxFeature = (MailboxFeature) AbstractC29061Hl.A06(anonymousClass4732, 66926);
                    InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
                    MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                    C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new LBQ(12, j2, mailboxFeature, mailboxFutureImplA04), false);
                    c8aq.A01 = (C4AO) mailboxFutureImplA04.addResultCallback(new C187208rO(obj4, 40));
                    break;
                }
        }
    }
}

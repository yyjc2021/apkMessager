package p000X;

import android.net.Uri;
import androidx.lifecycle.LiveData;
import com.facebook.community.mca.MailboxCommunityJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mca.MailboxObservableImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.simplejni.NativeHolder;
import com.facebook.xapp.messaging.polls.model.PollDetails;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.Th6, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59033Th6 implements MailboxCallback {

    /* renamed from: $t */
    public final int f3390$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    public C59033Th6(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.f3390$t = i;
        this.A02 = obj4;
        this.A04 = obj2;
        this.A01 = obj3;
        this.A03 = obj5;
        this.A00 = obj;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        NativeHolder nativeHolder;
        MailboxObservableImpl mailboxObservableImpl;
        Object obj2;
        C0Ma c0Ma;
        String string;
        EnumC56823SXl enumC56823SXl;
        EnumC77263iL enumC77263iL;
        AbstractC09640Lv s9m;
        Object obj3;
        String string2;
        Object obj4;
        switch (this.f3390$t) {
            case 0:
                nativeHolder = (NativeHolder) MailboxCommunityJNI.dispatchOOOOO(26, obj, this.A02, this.A01, new C56244Ryt(this, 3));
                mailboxObservableImpl = (MailboxObservableImpl) this.A03;
                obj2 = this.A04;
                AbstractC89134Dp abstractC89134Dp = (AbstractC89134Dp) obj2;
                abstractC89134Dp.A01(nativeHolder);
                mailboxObservableImpl.setResult(abstractC89134Dp);
                break;
            case 1:
                nativeHolder = (NativeHolder) MailboxCommunityJNI.dispatchOOOOOZ(28, obj, this.A01, this.A04, new C56244Ryt(this, 4), false);
                mailboxObservableImpl = (MailboxObservableImpl) this.A02;
                obj2 = this.A03;
                AbstractC89134Dp abstractC89134Dp2 = (AbstractC89134Dp) obj2;
                abstractC89134Dp2.A01(nativeHolder);
                mailboxObservableImpl.setResult(abstractC89134Dp2);
                break;
            case 2:
                Mailbox mailbox = (Mailbox) obj;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, (MailboxFutureImpl) this.A01, false, 0, 1, AbstractC56224RyX.A0Z(C52312Tn.A00, mailbox, this.A04), (PrivacyContext) this.A02, "MCAMailboxHighlightsTab", "AddRealtimeSeenState", C56231Ryf.A00(this, 141));
                break;
            case 3:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                c0Ma = (C0Ma) this.A01;
                C24750yX.A0F(c0Ma);
                if (mailboxNullable == null || (obj3 = mailboxNullable.value) == null || (string = obj3.toString()) == null) {
                    string = "-1";
                }
                EnumC198449Za enumC198449Za = (EnumC198449Za) this.A00;
                enumC56823SXl = (EnumC56823SXl) this.A02;
                enumC77263iL = (EnumC77263iL) this.A03;
                s9m = new S9M();
                s9m.A07("thread_id", string);
                s9m.A01(enumC198449Za, "entry_point");
                AbstractC56225RyY.A1C(enumC56823SXl, enumC77263iL, c0Ma, s9m);
                break;
            case 4:
                MailboxNullable mailboxNullable2 = (MailboxNullable) obj;
                c0Ma = (C0Ma) this.A01;
                C24750yX.A0F(c0Ma);
                EnumC198449Za enumC198449Za2 = (EnumC198449Za) this.A00;
                if (mailboxNullable2 == null || (obj4 = mailboxNullable2.value) == null || (string2 = obj4.toString()) == null) {
                    string2 = "-1";
                }
                enumC56823SXl = (EnumC56823SXl) this.A02;
                enumC77263iL = (EnumC77263iL) this.A03;
                s9m = new S9Q();
                AbstractC56224RyX.A0s(enumC198449Za2, s9m, string2);
                AbstractC56225RyY.A1C(enumC56823SXl, enumC77263iL, c0Ma, s9m);
                break;
            default:
                List list = (List) this.A02;
                ECS ecs = (ECS) ((MailboxNullable) obj).value;
                PollDetails pollDetailsA0c = (PollDetails) this.A01;
                if (ecs != null) {
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                    ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                    int iA04 = C18N.A04(ecs);
                    for (int i = 0; i < iA04; i++) {
                        if (ecs.mResultSet.getLong(i, 0) == pollDetailsA0c.A02) {
                            arrayListA0t.add(String.valueOf(ecs.mResultSet.getLong(i, 2)));
                            arrayListA0t2.add(String.valueOf(ecs.mResultSet.getString(i, 4)));
                            try {
                                Uri uriA04 = C0C4.A04(String.valueOf(ecs.mResultSet.getString(i, 6)));
                                if (uriA04 != null) {
                                    arrayListA0t3.add(uriA04);
                                }
                            } catch (SecurityException | UnsupportedOperationException unused) {
                            }
                        }
                    }
                    C2N6.A06(pollDetailsA0c);
                    pollDetailsA0c = AbstractC56226RyZ.A0c(pollDetailsA0c, arrayListA0t, arrayListA0t2, arrayListA0t3);
                }
                list.add(pollDetailsA0c);
                if (list.size() == ((List) this.A03).size()) {
                    ((LiveData) this.A00).postValue(list);
                    break;
                }
                break;
        }
    }
}

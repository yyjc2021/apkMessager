package p000X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.orcaslim.mca.MailboxOrcaSlim$ThreadListObserverCallback;
import com.facebook.orcaslim.mca.MailboxOrcaSlimJNI;
import com.facebook.simplejni.NativeHolder;
import java.util.List;
import java.util.Set;

/* renamed from: X.1TG */
/* loaded from: classes2.dex */
public final class C1TG extends MailboxFeature {
    public static L7B A00 = new C62422sC(9);

    public MailboxFutureImpl A00(MailboxOrcaSlim$ThreadListObserverCallback mailboxOrcaSlim$ThreadListObserverCallback, Number number, String str, List list, List list2, int i, int i2, int i3, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(1);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        if (!interfaceExecutorC879147rARm.CtE(new MailboxCallback() { // from class: X.1V1
            public final /* synthetic */ int A00;
            public final /* synthetic */ int A01;
            public final /* synthetic */ int A02;
            public final /* synthetic */ MailboxFutureImpl A03;
            public final /* synthetic */ MailboxOrcaSlim$ThreadListObserverCallback A04;
            public final /* synthetic */ C1Uz A05;
            public final /* synthetic */ C1TG A06;
            public final /* synthetic */ Number A07;
            public final /* synthetic */ String A08;
            public final /* synthetic */ List A09;
            public final /* synthetic */ List A0A;
            public final /* synthetic */ boolean A0B;
            public final /* synthetic */ boolean A0C;
            public final /* synthetic */ boolean A0D;
            public final /* synthetic */ boolean A0E;
            public final /* synthetic */ boolean A0F;
            public final /* synthetic */ boolean A0G;
            public final /* synthetic */ boolean A0H;
            public final /* synthetic */ boolean A0I;

            public C1V1(MailboxFutureImpl mailboxFutureImpl2, MailboxOrcaSlim$ThreadListObserverCallback mailboxOrcaSlim$ThreadListObserverCallback2, C1Uz c1Uz, C1TG this, Number number2, String str2, List list3, List list22, int i4, int i22, int i32, boolean z9, boolean z22, boolean z32, boolean z42, boolean z52, boolean z62, boolean z72, boolean z82) {
                c1tg = this;
                i = i4;
                i = i22;
                i = i32;
                str = str2;
                list = list3;
                list = list22;
                number = number2;
                c1Uz = c1Uz;
                mailboxOrcaSlim$ThreadListObserverCallback = mailboxOrcaSlim$ThreadListObserverCallback2;
                z = z9;
                z = z22;
                z = z32;
                z = z42;
                z = z52;
                z = z62;
                z = z72;
                z = z82;
                mailboxFutureImpl = mailboxFutureImpl2;
            }

            @Override // com.facebook.msys.mca.MailboxCallback
            public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
                int i4 = i;
                int i5 = i;
                int i6 = i;
                String str2 = str;
                List list3 = list;
                List list4 = list;
                Number number2 = number;
                C1Uz c1Uz = c1Uz;
                NativeHolder nativeHolder = (NativeHolder) MailboxOrcaSlimJNI.dispatchOIIIOOOOOOZZZZZZZZZZ(2, i4, i5, i6, obj, str2, list3, list4, number2, new MailboxOrcaSlim$ThreadListObserverCallback(c1Uz, mailboxOrcaSlim$ThreadListObserverCallback) { // from class: X.1Yv
                    public final AbstractC89134Dp A00;
                    public final MailboxOrcaSlim$ThreadListObserverCallback A01;

                    public C32271Yv(AbstractC89134Dp c1Uz2, MailboxOrcaSlim$ThreadListObserverCallback mailboxOrcaSlim$ThreadListObserverCallback2) {
                        this.A00 = c1Uz2;
                        this.A01 = mailboxOrcaSlim$ThreadListObserverCallback2;
                    }

                    @Override // com.facebook.orcaslim.mca.MailboxOrcaSlim$ThreadListObserverCallback
                    public void callback(C2JS c2js2, C2JT c2jt2, C2JU c2ju2, Set set2, boolean z9, int i42, String str22) {
                        this.A00.setResult(new Object(c2ju2, c2js2, c2jt2, set2) { // from class: X.2JV
                            public final C2JU A00;
                            public final C2JS A01;
                            public final C2JT A02;
                            public final Set A03;

                            public C2JV(C2JU c2ju22, C2JS c2js22, C2JT c2jt22, Set set22) {
                                this.A01 = c2js22;
                                this.A02 = c2jt22;
                                this.A00 = c2ju22;
                                this.A03 = set22;
                            }
                        });
                        MailboxOrcaSlim$ThreadListObserverCallback mailboxOrcaSlim$ThreadListObserverCallback2 = this.A01;
                        if (mailboxOrcaSlim$ThreadListObserverCallback2 != null) {
                            mailboxOrcaSlim$ThreadListObserverCallback2.callback(c2js22, c2jt22, c2ju22, set22, z9, i42, str22);
                        }
                    }
                }, z, true, z, z, z, true, z, z, z, z);
                MailboxFutureImpl mailboxFutureImpl2 = mailboxFutureImpl;
                c1Uz2.A01(nativeHolder);
                mailboxFutureImpl2.setResult(c1Uz2);
            }
        })) {
            mailboxFutureImpl2.A08();
        }
        return mailboxFutureImpl2;
    }
}

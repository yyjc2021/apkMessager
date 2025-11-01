package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.messages.Message;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NoteTypeEnum;
import com.facebook.smartcapture.logging.SmartCaptureQpl;
import com.facebook.xapp.messaging.threadview.model.aibotforwarded.AiForwardedMetadata;
import com.facebook.xapp.messaging.threadview.model.aigenerated.AIGeneratedMetadata;
import com.facebook.xapp.messaging.threadview.model.highlightstab.HighlightsTabMetadata;
import com.facebook.xapp.messaging.threadview.model.note.NoteMetadata;
import com.facebook.xapp.messaging.threadview.model.wearablesattribution.WearablesAttributionMessageMetadata;
import java.util.concurrent.Executor;

/* renamed from: X.5QX */
/* loaded from: classes4.dex */
public final class C5QX {
    public final FbUserSession A00;
    public final C273418w A01;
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
    public final C273418w A0D;
    public final C273418w A0E;
    public final C273418w A0F;
    public final C273418w A0G;
    public final C273418w A0H;
    public final C273418w A0I;

    public C5QX(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A08 = AbstractC29061Hl.A02(fbUserSession, 98354);
        this.A07 = AbstractC29061Hl.A02(fbUserSession, 82436);
        this.A0I = AbstractC29061Hl.A02(fbUserSession, 100916);
        this.A0B = AbstractC29061Hl.A02(fbUserSession, 82991);
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 66213);
        this.A05 = AbstractC29061Hl.A02(fbUserSession, 81934);
        this.A0H = C273518x.A00(114698);
        this.A04 = C273318u.A00(68352);
        this.A01 = C273318u.A00(83293);
        this.A0F = C273318u.A00(99933);
        this.A02 = C273518x.A00(99932);
        this.A0G = C273318u.A00(67523);
        this.A0A = C273518x.A00(68564);
        this.A09 = AbstractC29061Hl.A02(fbUserSession, 65701);
        this.A06 = AbstractC29061Hl.A02(fbUserSession, 66407);
        this.A0D = AbstractC29061Hl.A02(fbUserSession, 65623);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A0E = C273318u.A01(contextA00, 99300);
        this.A0C = C273518x.A00(16436);
    }

    public static final int A00(String str) {
        if (str == null || str.length() == 0) {
            return 0;
        }
        int iHashCode = str.hashCode();
        return iHashCode != -1078030475 ? iHashCode != 102742843 ? (iHashCode == 109548807 && str.equals("small")) ? 1 : 0 : str.equals("large") ? 3 : 0 : str.equals(SmartCaptureQpl.ANNOTATION_KEY_MEDIUM) ? 2 : 0;
    }

    public static final C113765Vi A01(Message message) {
        EES ees = new EES();
        AiForwardedMetadata aiForwardedMetadata = message.A0m;
        if (aiForwardedMetadata != null) {
            new C5WV().A6l(ees, aiForwardedMetadata);
        }
        HighlightsTabMetadata highlightsTabMetadata = message.A0r;
        if (highlightsTabMetadata != null) {
            new C5WN().A6l(ees, highlightsTabMetadata);
        } else {
            NoteMetadata noteMetadata = message.A0v;
            if (noteMetadata != null) {
                new C5WP().A6l(ees, noteMetadata);
            } else {
                AIGeneratedMetadata aIGeneratedMetadata = message.A0n;
                if (aIGeneratedMetadata != null) {
                    new C5WX().A6l(ees, aIGeneratedMetadata);
                } else {
                    WearablesAttributionMessageMetadata wearablesAttributionMessageMetadata = message.A0x;
                    if (wearablesAttributionMessageMetadata != null) {
                        new C5WL().A6l(ees, wearablesAttributionMessageMetadata);
                    }
                }
            }
        }
        return new C113765Vi(ees.A00);
    }

    public static final C30276EGe A02(C5QX c5qx) {
        return (C30276EGe) c5qx.A0I.A00.get();
    }

    public static final String A03(Note note) {
        String str = note.A0M;
        NoteTypeEnum noteTypeEnum = note.A0C;
        if (!AbstractC56632gB.A00(noteTypeEnum)) {
            return str;
        }
        String str2 = note.A0L;
        String str3 = note.A0J;
        NoteTypeEnum noteTypeEnum2 = NoteTypeEnum.A05;
        StringBuilder sbA0n = AnonymousClass001.A0n("\u1f3b5 ");
        sbA0n.append(str2);
        sbA0n.append('\n');
        if (noteTypeEnum == noteTypeEnum2) {
            sbA0n.append(str3);
        } else {
            sbA0n.append(str3);
            sbA0n.append('\n');
            sbA0n.append(str);
        }
        return sbA0n.toString();
    }

    public final void A04() {
        C22A.A04((C22A) C273418w.A0D(this.A03), ((C30851Pw) C273418w.A0D(this.A0H)).A03()).A04(new C48Y() { // from class: X.7by
            @Override // p000X.C48Y
            public /* bridge */ /* synthetic */ void Ct4(Object obj) {
                if (obj instanceof C93844aN) {
                    return;
                }
                C18960nH.A0E("MsysAdvancedCryptoMutationService", "Encrypted-Backup remote backup fails.");
            }
        });
    }

    public final void A05() {
        C22B c22b = ((C22A) C273418w.A0D(this.A03)).A00;
        C22I c22i = new C22I();
        C22D c22d = c22b.A05;
        InterfaceExecutorC879147r interfaceExecutorC879147rA0I = C18O.A0I(c22d);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0I);
        C18P.A19(mailboxFutureImplA04, interfaceExecutorC879147rA0I, new C56257Rz9(c22d, mailboxFutureImplA04, 8));
        mailboxFutureImplA04.addResultCallback(new C22406Al6(c22i, 1));
        c22i.A04(new C48Y() { // from class: X.7bz
            @Override // p000X.C48Y
            public /* bridge */ /* synthetic */ void Ct4(Object obj) {
            }
        });
    }

    public final void A06(MailboxCallback mailboxCallback, long j) {
        MailboxFeature mailboxFeature = (MailboxFeature) this.A05.A00.get();
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        if (!interfaceExecutorC879147rARm.CtE(new Rz1(1, j, mailboxFeature, mailboxFutureImpl))) {
            mailboxFutureImpl.cancel(false);
        }
        mailboxFutureImpl.Cwv((Executor) this.A0C.A00.get());
        mailboxFutureImpl.D4A(mailboxCallback);
    }
}

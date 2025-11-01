package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import java.util.List;
import java.util.Map;

/* renamed from: X.TiM, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59109TiM implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ MailboxFutureImpl A03;
    public final /* synthetic */ MailboxFutureImpl A04;
    public final /* synthetic */ PrivacyContext A05;
    public final /* synthetic */ C476027o A06;
    public final /* synthetic */ Boolean A07;
    public final /* synthetic */ Boolean A08;
    public final /* synthetic */ Number A09;
    public final /* synthetic */ Number A0A;
    public final /* synthetic */ Number A0B;
    public final /* synthetic */ Number A0C;
    public final /* synthetic */ Number A0D;
    public final /* synthetic */ Number A0E;
    public final /* synthetic */ Number A0F;
    public final /* synthetic */ String A0G;
    public final /* synthetic */ String A0H;
    public final /* synthetic */ String A0I;
    public final /* synthetic */ String A0J;
    public final /* synthetic */ String A0K;
    public final /* synthetic */ String A0L;
    public final /* synthetic */ String A0M;
    public final /* synthetic */ String A0N;
    public final /* synthetic */ List A0O;
    public final /* synthetic */ List A0P;
    public final /* synthetic */ Map A0Q;
    public final /* synthetic */ boolean A0R;

    public C59109TiM(MailboxFutureImpl mailboxFutureImpl, MailboxFutureImpl mailboxFutureImpl2, PrivacyContext privacyContext, C476027o c476027o, Boolean bool, Boolean bool2, Number number, Number number2, Number number3, Number number4, Number number5, Number number6, Number number7, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, List list, List list2, Map map, int i, int i2, long j, boolean z) {
        this.A06 = c476027o;
        this.A04 = mailboxFutureImpl;
        this.A03 = mailboxFutureImpl2;
        this.A05 = privacyContext;
        this.A01 = i;
        this.A00 = i2;
        this.A02 = j;
        this.A0N = str;
        this.A0K = str2;
        this.A08 = bool;
        this.A0F = number;
        this.A0A = number2;
        this.A0M = str3;
        this.A0L = str4;
        this.A0E = number3;
        this.A0J = str5;
        this.A0H = str6;
        this.A09 = number4;
        this.A0P = list;
        this.A0C = number5;
        this.A0Q = map;
        this.A0O = list2;
        this.A0D = number6;
        this.A0G = str7;
        this.A07 = bool2;
        this.A0B = number7;
        this.A0I = str8;
        this.A0R = z;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, this.A03, false, 0, 1, MailboxFeature.listenForTaskCompletion(C476027o.A00, this.A04, mailbox), this.A05, "MCAMailboxStatus", "RichStatusOptimisticCreate", C56229Ryd.A00(this, 131));
    }
}

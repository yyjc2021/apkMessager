package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.media.viewer.theme.MediaViewerTheme;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;

/* loaded from: classes5.dex */
public final class AF5 implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ MigColorScheme A02;
    public final /* synthetic */ C113045Rr A03;
    public final /* synthetic */ Executor A04;
    public final /* synthetic */ Function1 A05;

    public AF5(FbUserSession fbUserSession, MigColorScheme migColorScheme, C113045Rr c113045Rr, Executor executor, Function1 function1, int i) {
        this.A00 = i;
        this.A03 = c113045Rr;
        this.A01 = fbUserSession;
        this.A04 = executor;
        this.A02 = migColorScheme;
        this.A05 = function1;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00cd  */
    @Override // com.facebook.msys.mca.MailboxCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        ECS ecs;
        int iB7P;
        List listA0w;
        Object[] array;
        Integer numA0f;
        MailboxNullable mailboxNullable = (MailboxNullable) obj;
        if (mailboxNullable == null || (ecs = (ECS) mailboxNullable.value) == null) {
            this.A05.invoke(null);
            return;
        }
        int integer = ecs.mResultSet.getInteger(0, 14);
        int i = this.A00;
        if (integer != i) {
            long j = ecs.mResultSet.getLong(0, 13);
            C113045Rr c113045Rr = this.A03;
            Long lValueOf = Long.valueOf(ecs.mResultSet.getLong(0, 0));
            Long lA0c = C18O.A0c(((FbUserSessionImpl) this.A01).A00);
            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c113045Rr, 0);
            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
            C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new Gx9(2, c113045Rr, lA0c, mailboxFutureImplA04, 4096, lValueOf), false);
            mailboxFutureImplA04.addResultCallback(this.A04, new C35645Gwu(i, 2, j, this.A05, this.A02));
            return;
        }
        MigColorScheme migColorScheme = this.A02;
        Integer nullableInteger = ecs.mResultSet.getNullableInteger(0, 15);
        int iIntValue = nullableInteger != null ? nullableInteger.intValue() : migColorScheme.BHB();
        Integer nullableInteger2 = ecs.mResultSet.getNullableInteger(0, 25);
        int iIntValue2 = nullableInteger2 != null ? nullableInteger2.intValue() : migColorScheme.BHB();
        String string = ecs.mResultSet.getString(0, 36);
        if (string == null || (listA0w = C18O.A0w(string, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0)) == null || (array = listA0w.toArray(new String[0])) == null) {
            iB7P = migColorScheme.B7P();
        } else {
            String str = (String) (array.length == 0 ? null : array[0]);
            if (str != null && (numA0f = AbstractC18180ln.A0f(str, 10)) != null) {
                iB7P = numA0f.intValue();
            }
        }
        Integer nullableInteger3 = ecs.mResultSet.getNullableInteger(0, 16);
        if (nullableInteger3 != null) {
            iB7P = nullableInteger3.intValue();
        }
        this.A05.invoke(new MediaViewerTheme(null, iIntValue2, iIntValue, iB7P));
    }
}

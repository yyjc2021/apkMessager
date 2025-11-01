package p000X;

import android.net.Uri;
import android.os.ConditionVariable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.Nhq, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC49166Nhq implements InterfaceC876346d {
    public final C0M4 A01 = C271818c.A00(68348);
    public final C0M4 A00 = C271818c.A00(16536);

    @Override // p000X.InterfaceC876346d
    public final MMV getExtraFileFromWorkerThread(FbUserSession fbUserSession, File file) {
        String strA0V;
        if (((C1GI) this.A00.get()).A01(fbUserSession)) {
            this.A01.get();
            if (!C18N.A1X(C1CO.A0A(fbUserSession), 36315477496440647L)) {
                ConditionVariable conditionVariable = new ConditionVariable();
                AtomicReference atomicReference = new AtomicReference();
                if (!((C4GJ) C1C7.A04(fbUserSession, 16585)).A08(new C49639Nrz(9, conditionVariable, this, atomicReference))) {
                    conditionVariable.open();
                }
                if (conditionVariable.block(LocationComponentOptions.STALE_STATE_DELAY_MS)) {
                    Mailbox mailbox = (Mailbox) atomicReference.get();
                    if (mailbox == null) {
                        strA0V = "Mailbox is null";
                    } else {
                        HashMap mapA0w = AnonymousClass001.A0w();
                        int iA0s = this instanceof C46252Luw ? AbstractC22354AkF.A0s() : this instanceof C46251Luv ? AbstractC93734aB.A10() : this instanceof C46250Luu ? AbstractC165607oQ.A11() : this instanceof C46249Lut ? 5 : AbstractC36436HSr.A0m();
                        AbstractC93744aC.A1M(Uri.fromFile(file), iA0s, mapA0w);
                        ConditionVariable conditionVariable2 = new ConditionVariable();
                        AtomicReference atomicReference2 = new AtomicReference();
                        L7B l7b = C46260LvC.A00;
                        C46260LvC c46260LvC = new C46260LvC(new C2SA(mailbox));
                        InterfaceExecutorC879147r interfaceExecutorC879147rA0I = C18O.A0I(c46260LvC);
                        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0I);
                        C18P.A19(mailboxFutureImplA04, interfaceExecutorC879147rA0I, new C49639Nrz(1, mailboxFutureImplA04, c46260LvC, mapA0w));
                        mailboxFutureImplA04.addResultCallback(new C49639Nrz(10, conditionVariable2, this, atomicReference2));
                        if (conditionVariable2.block(LocationComponentOptions.STALE_STATE_DELAY_MS)) {
                            Map map = (Map) atomicReference2.get();
                            if (map == null || !map.containsKey(iA0s)) {
                                strA0V = "Database redaction result not available";
                            } else {
                                int iA01 = AnonymousClass001.A01(map.get(iA0s));
                                if (iA01 == 0) {
                                    return LVP.A00;
                                }
                                strA0V = AbstractC10760Rg.A0V("Database redaction failed with error code: ", iA01);
                            }
                        } else {
                            strA0V = "Database redaction operation timed out";
                        }
                    }
                } else {
                    strA0V = "Mailbox timeout occurred";
                }
            } else {
                strA0V = "Database upload to flytrap is disabled";
            }
        } else {
            strA0V = "MSYS is not bootstrapped";
        }
        return new LVO(strA0V);
    }

    @Override // p000X.InterfaceC876346d
    public String getFilename() {
        return this instanceof C46252Luw ? "databaseReverb.db" : this instanceof C46251Luv ? "msys_debug_database.bin" : this instanceof C46250Luu ? "databaseIncoming.db" : this instanceof C46249Lut ? "databaseEncryptedBackups.db" : "databaseCrypto.db";
    }

    @Override // p000X.InterfaceC876346d
    public boolean getShouldSendSynchronously__DO_NOT_USE_OR_YOU_WILL_GET_FIRED() {
        AbstractC93764aE.A0i();
        return !((MobileConfigUnsafeContext) C1CO.A08()).Ac5(36310581239612061L, false);
    }

    @Override // p000X.InterfaceC876346d
    public String getTag() {
        return this instanceof C46252Luw ? "MsysReverbDatabaseFileProvider" : this instanceof C46251Luv ? "MsysMainDatabaseFileProvider" : this instanceof C46250Luu ? "MsysIncomingDatabaseFileProvider" : this instanceof C46249Lut ? "MsysEncryptedBackupsDatabaseFileProvider" : "MsysCryptoDatabaseFileProvider";
    }

    @Override // p000X.InterfaceC876346d
    public boolean isMemoryIntensive() {
        return true;
    }

    @Override // p000X.InterfaceC876346d
    public boolean isUserIdentifiable() {
        return false;
    }

    @Override // p000X.InterfaceC876346d
    public void prepareDataForWriting(FbUserSession fbUserSession) {
    }
}

package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.media.prefetch.XMACacheData;
import com.facebook.messaging.model.messages.Message;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.stash.core.Stash;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InvalidClassException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.StreamCorruptedException;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: X.6fj */
/* loaded from: classes4.dex */
public final class C139336fj {
    public static int A0A;
    public static long A0B;
    public Stash A00;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A05;
    public final C123085qr A06;
    public final ScheduledExecutorService A07;
    public final Context A08;
    public final C49Y A09;
    public final C0NH A01 = (C0NH) C272118f.A01(65727);
    public final C273418w A04 = C273518x.A00(16437);

    public C139336fj() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A06 = (C123085qr) AbstractC272018e.A07(contextA00, 99702);
        Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA002);
        this.A08 = contextA002;
        this.A09 = (C49Y) C28231Dh.A01(contextA002, 65619);
        this.A07 = (ScheduledExecutorService) C272118f.A01(16427);
        this.A02 = C273518x.A00(131160);
        this.A05 = C273518x.A00(67578);
        this.A03 = C273518x.A00(67028);
    }

    private final Stash A00() {
        if (this.A00 == null) {
            try {
                this.A00 = ((C50722Lj) this.A05.A00.get()).AMI(649745804);
                A0A = 0;
            } catch (Exception e) {
                A0A++;
                A0B = ((InterfaceC17960lN) this.A02.A00.get()).now();
                C18960nH.A06(C139336fj.class, "Failed to initialize DiskCache for dash manifest cd_v2", e);
            }
        }
        return this.A00;
    }

    public static final void A01(FbUserSession fbUserSession, C139336fj c139336fj, Message message, Integer num, String str, int i, int i2) {
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A06(TraceFieldType.VideoId, str);
        C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C7I7.class, null, "MessengerThreadVideoDashManifestQuery", null, "fbandroid", null, 1957650705, 0, 2531264440L, 2531264440L, false, true));
        AbstractC93754aD.A1B(c84793wtA0F, false);
        C2AH c2ahA01 = C2AA.A01(new C62682sc(8), C1O9.A02(fbUserSession).A03(c84793wtA0F));
        C273418w.A0J(c139336fj.A04, new C35945H8j(fbUserSession, c139336fj, message, num, str, i, i2, 1), c2ahA01);
    }

    private final boolean A02() {
        int i = A0A;
        if (i != 0) {
            return ((InterfaceC17960lN) this.A02.A00.get()).now() - A0B <= ((long) Math.min(10, i)) * 60000;
        }
        return false;
    }

    public final XMACacheData A03(FbUserSession fbUserSession, String str) throws IOException {
        XMACacheData xMACacheData;
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(str, 1);
        Stash stashA00 = A00();
        if (stashA00 == null) {
            return null;
        }
        try {
            InputStream inputStream = stashA00.read(str);
            if (inputStream != null) {
                try {
                    try {
                        try {
                            xMACacheData = (XMACacheData) new ObjectInputStream(inputStream).readObject();
                        } catch (InvalidClassException | StreamCorruptedException e) {
                            C18960nH.A06(C139336fj.class, "xma_attachment_cache_deserialization_failed due to code changes in XMACacheData", e);
                        }
                    } catch (IOException | ClassNotFoundException e2) {
                        this.A01.softReport("xma_attachment_cache_deserialization_failed", e2);
                    }
                    inputStream.close();
                } finally {
                }
            } else {
                xMACacheData = null;
                if (inputStream != null) {
                    inputStream.close();
                }
            }
            return xMACacheData;
        } catch (IOException unused) {
            return null;
        }
    }

    public final void A04(FbUserSession fbUserSession, Message message, Integer num, String str, int i, int i2) {
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(num, 1);
        C24750yX.A0G(str, 3);
        if (A02()) {
            return;
        }
        if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342165281348340513L)) {
            A01(fbUserSession, this, message, num, str, i, i2);
            return;
        }
        C1I7 c1i7 = (C1I7) AbstractC272018e.A05(67032);
        C1IT c1it = (C1IT) this.A03.A00.get();
        c1i7.A03 = "GraphQL";
        c1i7.A03("MessengerThreadVideoDashManifestQuery");
        c1i7.A02("Background");
        c1i7.A04 = AbstractC10760Rg.A0Z(message != null ? message.A1f : null, str);
        c1i7.A01 = new HFH(fbUserSession, this, message, num, str, i, i2);
        c1it.A03(c1i7.A01(), "ReplaceExisting");
    }

    public final void A05(FbUserSession fbUserSession, Message message, Integer num, String str, int i, int i2) {
        C18O.A1L(fbUserSession, 0, str);
        if (A02()) {
            return;
        }
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A06(TraceFieldType.VideoId, str);
        C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C7I8.class, null, "VideoDashManifestQuery", null, "fbandroid", null, 667449539, 0, 1606449808L, 1606449808L, false, true));
        AbstractC93754aD.A1B(c84793wtA0F, false);
        C2AH c2ahA01 = C2AA.A01(new C62682sc(8), C1O9.A02(fbUserSession).A03(c84793wtA0F));
        C273418w.A0J(this.A04, new C35945H8j(fbUserSession, this, message, num, str, i, i2, 0), c2ahA01);
    }

    public final void A06(XMACacheData xMACacheData, String str) {
        Intent intentA08 = AnonymousClass001.A08("com.facebook.orca.media.xma.XMA_DASH_MANIFEST_UPDATE");
        intentA08.putExtra("xma_cache_data", (Parcelable) xMACacheData);
        intentA08.putExtra(TraceFieldType.VideoId, str);
        this.A09.Cur(intentA08);
    }

    public final boolean A07(FbUserSession fbUserSession, XMACacheData xMACacheData, String str) throws IOException {
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0H(str, 1, xMACacheData);
        Stash stashA00 = A00();
        if (stashA00 == null) {
            return false;
        }
        try {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                objectOutputStream.writeObject(xMACacheData);
                objectOutputStream.flush();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                if (byteArray != null) {
                    stashA00.write(str, byteArray);
                    A0A = 0;
                    return true;
                }
            } catch (IOException e) {
                this.A01.softReport("xma_attachment_cache_serialization_failed", e);
            }
            A0A++;
            A0B = C273418w.A00(this.A02);
            return false;
        } catch (IOException unused) {
            A0A++;
            A0B = C273418w.A00(this.A02);
            return false;
        }
    }
}

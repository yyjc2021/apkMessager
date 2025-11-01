package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rsys.call.gen.CallModel;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.8Kv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C176268Kv extends AbstractC191338zW {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public AbstractC190198xY A07;
    public C4JB A08;
    public AbstractC191298zS A09;
    public C4I1 A0A;

    /* JADX WARN: Removed duplicated region for block: B:13:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(C176268Kv c176268Kv) {
        boolean z;
        C80023nd c80023ndA0M;
        ImmutableList.m410of();
        boolean z2 = AbstractC165637oT.A1Y(c176268Kv.A06) && ((c80023ndA0M = C8r3.A0M(c176268Kv)) == null || !C8JG.A00(c80023ndA0M).A00());
        if (!AbstractC165637oT.A1X(c176268Kv.A04)) {
            z = AbstractC165637oT.A0a(c176268Kv.A03).A02 == 2;
        }
        CallModel callModelA00 = AbstractC186988qx.A00(c176268Kv.A05.A00);
        ImmutableList.Builder builder = ImmutableList.builder();
        Iterator it = C8R2.A07(callModelA00).iterator();
        while (it.hasNext()) {
            builder.add(it.next());
        }
        ImmutableList immutableListA01 = C1C4.A01(builder);
        C21221ADc c21221ADc = new C21221ADc();
        c21221ADc.A01 = z2;
        c21221ADc.A02 = z;
        c21221ADc.A00 = immutableListA01;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c176268Kv.A0a(c21221ADc);
    }
}

package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.PrivacyContextCoding;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.EnumMap;

/* renamed from: X.6sh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C146516sh {
    public final C140336hR A00;
    public final C273418w A01;
    public final PrivacyContext A02;
    public final FbUserSession A03;

    public C146516sh(FbUserSession fbUserSession) {
        this.A03 = fbUserSession;
        this.A00 = (C140336hR) C1C7.A02(null, fbUserSession, 98329);
        PrivacyContext privacyContextNewPrivacyContextNative = PrivacyContextCoding.newPrivacyContextNative(null, "FBLegacyBroker", "195771409088126");
        C24750yX.A0C(privacyContextNewPrivacyContextNative);
        this.A02 = privacyContextNewPrivacyContextNative;
        this.A01 = C273518x.A00(284);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void A00(InterfaceC60077U6p interfaceC60077U6p, C146516sh c146516sh, SettableFuture settableFuture, long j) {
        EnumC25906CJe enumC25906CJe;
        EnumC25906CJe enumC25906CJe2;
        String strA04;
        ECS ecs = (ECS) interfaceC60077U6p;
        int iA04 = C18N.A04(ecs);
        if (iA04 > 0) {
            int i = iA04 - 1;
            int integer = ecs.mResultSet.getInteger(i, 1);
            if (integer == 4) {
                enumC25906CJe = EnumC25906CJe.A04;
            } else if (integer == 5) {
                enumC25906CJe = EnumC25906CJe.A02;
            } else if (integer != 7) {
                return;
            } else {
                enumC25906CJe = EnumC25906CJe.A03;
            }
            String string = ecs.mResultSet.getString(i, 0);
            C24750yX.A0C(string);
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            EnumMap enumMap = new EnumMap(EnumC25906CJe.class);
            while (-1 < i) {
                int integer2 = ecs.mResultSet.getInteger(i, 1);
                if (integer2 == 4) {
                    enumC25906CJe2 = EnumC25906CJe.A04;
                } else if (integer2 == 5) {
                    enumC25906CJe2 = EnumC25906CJe.A02;
                } else if (integer2 == 7) {
                    enumC25906CJe2 = EnumC25906CJe.A03;
                } else {
                    i--;
                }
                AnonymousClass001.A1E(enumC25906CJe2, enumMap, C18P.A03((Number) enumMap.get(enumC25906CJe2)) + 1);
                long j2 = ecs.mResultSet.getLong(i, 2);
                String string2 = ecs.mResultSet.getString(i, 3);
                String string3 = ecs.mResultSet.getString(i, 4);
                Long nullableLong = ecs.mResultSet.getNullableLong(i, 5);
                if (arrayListA0t.size() < 3) {
                    Long lValueOf = Long.valueOf(j2);
                    if (!arrayListA0t.contains(lValueOf) && (strA04 = ((C0C9) C273418w.A0D(c146516sh.A01)).A04(nullableLong, string2, string3, false)) != null) {
                        arrayListA0t2.add(strA04);
                        arrayListA0t.add(lValueOf);
                    }
                }
                i--;
            }
            settableFuture.set(!enumMap.isEmpty() ? new C144826pS(new BTS(enumC25906CJe, enumMap), null, string, arrayListA0t2, 0, j, true, false) : null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void A01(InterfaceC60078U6q interfaceC60078U6q, C146516sh c146516sh, SettableFuture settableFuture, long j) {
        String strA04;
        ECS ecs = (ECS) interfaceC60078U6q;
        int iA04 = C18N.A04(ecs);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        int i = iA04 - 1;
        while (-1 < i) {
            long j2 = ecs.mResultSet.getLong(i, 1);
            String string = ecs.mResultSet.getString(i, 2);
            String string2 = ecs.mResultSet.getString(i, 3);
            Long nullableLong = ecs.mResultSet.getNullableLong(i, 4);
            if (arrayListA0t.size() < 3) {
                Long lValueOf = Long.valueOf(j2);
                if (!arrayListA0t.contains(lValueOf) && (strA04 = ((C0C9) C273418w.A0D(c146516sh.A01)).A04(nullableLong, string, string2, false)) != null) {
                    arrayListA0t2.add(strA04);
                    arrayListA0t.add(lValueOf);
                }
            }
            if (arrayListA0t.size() >= 3) {
                break;
            } else {
                i--;
            }
        }
        settableFuture.set(iA04 > 0 ? new C144826pS(null, null, ecs.mResultSet.getString(i, 0), arrayListA0t2, iA04, j, true, false) : null);
    }
}

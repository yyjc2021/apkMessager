package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.1gv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C35961gv {
    public C36051h5 A00;
    public C1h0 A01;
    public List A02;
    public final Context A03;
    public final FbUserSession A04;
    public final C273418w A0B;
    public final C273418w A0D;
    public final C36001gz A0E;
    public final C35971gw A0F;
    public final C273418w A06 = C273518x.A00(16406);
    public final C273418w A08 = C273518x.A00(65663);
    public final C273418w A0C = C273518x.A00(131079);
    public final C273418w A07 = C273518x.A00(66958);
    public final C273418w A09 = C273518x.A00(68262);
    public final C273418w A0A = C273518x.A00(67501);
    public final C273418w A05 = C273518x.A00(67977);
    public final AtomicBoolean A0H = new AtomicBoolean(false);
    public final C63562uH A0G = new C63562uH(this, 1);

    public C35961gv(FbUserSession fbUserSession, Context context) {
        this.A03 = context;
        this.A04 = fbUserSession;
        this.A0F = (C35971gw) AbstractC272018e.A08(context, null, 16663);
        this.A0D = C273318u.A01(context, 67046);
        this.A0B = AbstractC29061Hl.A00(context, fbUserSession, 67406);
        this.A0E = (C36001gz) C1C7.A01(context, null, fbUserSession, 16665);
    }

    public static final ImmutableList A00(C35961gv c35961gv, List list) {
        ImmutableList.Builder builder = ImmutableList.builder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            User user = (User) it.next();
            String str = user.A17;
            Number number = (Number) ((AnonymousClass267) AbstractC29061Hl.A04(c35961gv.A03, c35961gv.A04, 16734)).A01.get(str);
            int iIntValue = number != null ? number.intValue() : -1;
            if (!C24750yX.areEqual(str, "-1") && iIntValue < 0) {
                builder.add((Object) user);
            }
        }
        int iA01 = ((C36011h1) c35961gv.A05.A00.get()).A01();
        ImmutableList immutableListBuild = builder.build();
        if (immutableListBuild.size() <= iA01) {
            return immutableListBuild;
        }
        ImmutableList immutableListSubList = immutableListBuild.subList(0, iA01);
        C24750yX.A0C(immutableListSubList);
        return immutableListSubList;
    }

    public static final List A01(List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            User user = (User) obj;
            if (!user.A0r.A00(74) && user.A02() == C2MA.NOT_BLOCKED) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final void A02(C35961gv c35961gv) {
        ImmutableList immutableListBuild;
        C36051h5 c36051h5 = c35961gv.A00;
        if (c36051h5 != null) {
            List list = c35961gv.A02;
            if (list != null) {
                ImmutableList.Builder builder = ImmutableList.builder();
                for (Object obj : list) {
                    Number number = (Number) ((AnonymousClass267) AbstractC29061Hl.A04(c35961gv.A03, c35961gv.A04, 16734)).A01.get(obj);
                    int iIntValue = number != null ? number.intValue() : -1;
                    if (!C24750yX.areEqual(obj, "-1") && iIntValue < 0) {
                        builder.add(obj);
                    }
                }
                int iA01 = ((C36011h1) c35961gv.A05.A00.get()).A01();
                immutableListBuild = builder.build();
                if (immutableListBuild.size() > iA01) {
                    immutableListBuild = immutableListBuild.subList(0, iA01);
                }
                c36051h5.A0C(immutableListBuild);
                c36051h5.A0B(c35961gv.A04);
            }
            immutableListBuild = ImmutableList.m410of();
            C24750yX.A0C(immutableListBuild);
            c36051h5.A0C(immutableListBuild);
            c36051h5.A0B(c35961gv.A04);
        }
    }
}

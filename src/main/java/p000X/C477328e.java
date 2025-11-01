package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.HashSet;

/* renamed from: X.28e */
/* loaded from: classes2.dex */
public final class C477328e {
    public final C273418w A00;
    public final FbUserSession A01;

    public C477328e(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A01 = fbUserSession;
        this.A00 = C273518x.A00(65745);
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x013d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C477928l A00(C473126d c473126d) {
        EnumC473326g enumC473326g;
        EnumC473326g enumC473326g2;
        int i;
        Integer numValueOf;
        Collection collection = c473126d.A05;
        ImmutableList immutableListBuild = null;
        Integer numValueOf2 = null;
        HashSet hashSet = new HashSet();
        boolean z = true;
        ImmutableList immutableListA01 = ((C477628h) this.A00.A00.get()).A01(collection);
        if (immutableListA01 != null) {
            if (!hashSet.contains("contactExactTypes")) {
                HashSet hashSet2 = new HashSet(hashSet);
                hashSet = hashSet2;
                hashSet2.add("contactExactTypes");
            }
            ImmutableList.Builder builder = new ImmutableList.Builder();
            if (c473126d.A07) {
                builder.add((Object) Long.valueOf(Long.parseLong(((FbUserSessionImpl) this.A01).A00)));
            }
            ImmutableList immutableListBuild2 = builder.build();
            if (immutableListBuild2 != null) {
                if (!hashSet.contains("contactIdsToExclude")) {
                    HashSet hashSet3 = new HashSet(hashSet);
                    hashSet = hashSet3;
                    hashSet3.add("contactIdsToExclude");
                }
                boolean z2 = c473126d.A09;
                boolean z3 = c473126d.A0A;
                Collection<UserKey> collection2 = c473126d.A06;
                if (collection2 != null) {
                    z = false;
                    if (collection2.isEmpty()) {
                        immutableListBuild = ImmutableList.m410of();
                    } else {
                        ImmutableList.Builder builder2 = ImmutableList.builder();
                        for (UserKey userKey : collection2) {
                            EnumC27841Bf enumC27841Bf = userKey.type;
                            if (enumC27841Bf == EnumC27841Bf.FACEBOOK || enumC27841Bf == EnumC27841Bf.FACEBOOK_CONTACT) {
                                String str = userKey.f3830id;
                                C24750yX.A0C(str);
                                builder2.add((Object) Long.valueOf(Long.parseLong(str)));
                            } else {
                                C18960nH.A0E("MsysQueryConverter", "Unsupported user type to include in OrcaContact query.");
                            }
                        }
                        immutableListBuild = builder2.build();
                    }
                    if (immutableListBuild != null) {
                        if (!hashSet.contains("contactIdsToInclude")) {
                            HashSet hashSet4 = new HashSet(hashSet);
                            hashSet = hashSet4;
                            hashSet4.add("contactIdsToInclude");
                        }
                        boolean z4 = c473126d.A0C ? false : true;
                        boolean z5 = c473126d.A0B;
                        EnumC473326g enumC473326g3 = EnumC473326g.A06;
                        enumC473326g = EnumC473326g.A03;
                        ImmutableList immutableListM412of = ImmutableList.m412of((Object) enumC473326g3, (Object) enumC473326g);
                        C24750yX.A0C(immutableListM412of);
                        String strName = immutableListM412of.contains(c473126d.A01) ? c473126d.A01.name() : null;
                        enumC473326g2 = c473126d.A01;
                        if (enumC473326g2 != enumC473326g) {
                            i = 21;
                        } else {
                            if (enumC473326g2 == EnumC473326g.A04) {
                                numValueOf2 = 1;
                            } else if (enumC473326g2 == EnumC473326g.A08) {
                                i = 3;
                            } else if (enumC473326g2 == EnumC473326g.A02) {
                                i = 34;
                            }
                            numValueOf = Integer.valueOf(c473126d.A00);
                            if (numValueOf != null) {
                                return new C477928l(immutableListA01, immutableListBuild2, immutableListBuild, null, numValueOf, 0, numValueOf2, null, strName, hashSet, z5, z4, z3, z, z2, c473126d.A0G, c473126d.A0H);
                            }
                            C2N6.A07(numValueOf, "maxResults");
                        }
                        numValueOf2 = Integer.valueOf(i);
                        numValueOf = Integer.valueOf(c473126d.A00);
                        if (numValueOf != null) {
                        }
                    } else {
                        C2N6.A07(immutableListBuild, "contactIdsToInclude");
                    }
                } else {
                    if (c473126d.A0C) {
                    }
                    if (c473126d.A0B) {
                    }
                    EnumC473326g enumC473326g32 = EnumC473326g.A06;
                    enumC473326g = EnumC473326g.A03;
                    ImmutableList immutableListM412of2 = ImmutableList.m412of((Object) enumC473326g32, (Object) enumC473326g);
                    C24750yX.A0C(immutableListM412of2);
                    if (immutableListM412of2.contains(c473126d.A01)) {
                    }
                    enumC473326g2 = c473126d.A01;
                    if (enumC473326g2 != enumC473326g) {
                    }
                    numValueOf2 = Integer.valueOf(i);
                    numValueOf = Integer.valueOf(c473126d.A00);
                    if (numValueOf != null) {
                    }
                }
            } else {
                C2N6.A07(immutableListBuild2, "contactIdsToExclude");
            }
        } else {
            C2N6.A07(immutableListA01, "contactExactTypes");
        }
        throw C0RU.createAndThrow();
    }
}

package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.List;

/* renamed from: X.AoJ */
/* loaded from: classes6.dex */
public final class C22600AoJ extends AbstractC874845h {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE, varArg = "items")
    public List A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A02;

    public C22600AoJ() {
        super("MigListItemSection");
        this.A01 = Collections.emptyList();
    }

    public static final boolean A00(InterfaceC163557ke interfaceC163557ke) {
        C24750yX.A0G(interfaceC163557ke, 0);
        if ((interfaceC163557ke instanceof C1086258j) || (interfaceC163557ke instanceof C1086058h)) {
            return true;
        }
        if (!(interfaceC163557ke instanceof AnonymousClass575)) {
            return false;
        }
        InterfaceC163557ke interfaceC163557ke2 = ((AnonymousClass575) interfaceC163557ke).A00;
        C24750yX.A0B(interfaceC163557ke2);
        return A00(interfaceC163557ke2);
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        FbUserSession fbUserSession = this.A00;
        List<ImmutableList> listBuild = this.A01;
        boolean z = this.A02;
        boolean zA1a = AbstractC22361AkM.A1a(c44101wk, fbUserSession, listBuild);
        if (listBuild.size() == zA1a && z) {
            ImmutableCollection immutableCollection = (ImmutableCollection) listBuild.get(0);
            C24750yX.A0G(immutableCollection, 0);
            if (immutableCollection.isEmpty()) {
                listBuild = ImmutableList.m410of();
            } else {
                ImmutableList.Builder builder = ImmutableList.builder();
                C4GG c4ggA0e = C18N.A0e(immutableCollection);
                ImmutableList.Builder builder2 = null;
                while (c4ggA0e.hasNext()) {
                    InterfaceC163557ke interfaceC163557ke = (InterfaceC163557ke) c4ggA0e.next();
                    C24750yX.A0F(interfaceC163557ke);
                    if (A00(interfaceC163557ke)) {
                        if (builder2 != null) {
                            builder.add((Object) builder2.build());
                        }
                        builder2 = ImmutableList.builder();
                    }
                    if (builder2 == null) {
                        builder2 = ImmutableList.builder();
                    }
                    builder2.add((Object) interfaceC163557ke);
                }
                if (builder2 != null) {
                    builder.add((Object) builder2.build());
                }
                listBuild = builder.build();
            }
            C24750yX.A0C(listBuild);
        }
        int iA00 = C0CS.A00(C41681s6.A00(c44101wk), 8.0f);
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        C51502Pv c51502PvA00 = C2Pu.A00(c44101wk);
        C51542Pz c51542PzA05 = C51532Py.A05(c44101wk);
        int i = 0;
        c51542PzA05.A2R(0);
        c51542PzA05.A2Q(0);
        c51542PzA05.A00.A02 = zA1a ? 1 : 0;
        c51502PvA00.A04(c51542PzA05);
        c45131yYA0W.A00(c51502PvA00);
        for (ImmutableList immutableList : listBuild) {
            if (!immutableList.isEmpty()) {
                C22599AoI c22599AoI = new C22599AoI();
                c22599AoI.A00 = fbUserSession;
                c22599AoI.A01 = immutableList;
                int i2 = i + 1;
                c22599AoI.A07 = String.valueOf(i);
                c45131yYA0W.A01(c22599AoI);
                if (iA00 > 0) {
                    C51502Pv c51502PvA002 = C2Pu.A00(c44101wk);
                    EGQ egqA05 = EGP.A05(c44101wk);
                    egqA05.A01.A00 = iA00;
                    egqA05.A02.set(0);
                    egqA05.A15(0);
                    c51502PvA002.A04(egqA05);
                    c45131yYA0W.A01(c51502PvA002.A01());
                }
                i = i2;
            }
        }
        C45141yZ c45141yZ = c45131yYA0W.A00;
        C24750yX.A0C(c45141yZ);
        return c45141yZ;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0022, code lost:
    
        if (r1.equals(r0) == false) goto L39;
     */
    @Override // p000X.AbstractC874845h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C22600AoJ c22600AoJ = (C22600AoJ) abstractC874845h;
                if (this.A02 == c22600AoJ.A02) {
                    FbUserSession fbUserSession = this.A00;
                    FbUserSession fbUserSession2 = c22600AoJ.A00;
                    if (fbUserSession == null) {
                        if (fbUserSession2 != null) {
                            return false;
                        }
                    }
                    List list = this.A01;
                    List list2 = c22600AoJ.A01;
                    if (list != null) {
                        if (!list.equals(list2)) {
                            return false;
                        }
                    } else if (list2 != null) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }
}

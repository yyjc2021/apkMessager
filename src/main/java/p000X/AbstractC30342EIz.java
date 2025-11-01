package p000X;

import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphservice.interfaces.PaginableList;
import com.facebook.graphservice.interfaces.Tree;
import com.facebook.graphservice.tree.TreeBuilderJNI;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.archive.MontageArchiveFragment;
import com.facebook.messaging.montage.viewer.MontageViewerActivity;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.orca.threadview.ThreadViewActivity;
import com.facebook.user.model.UserKey;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.Map;

/* renamed from: X.EIz */
/* loaded from: classes7.dex */
public abstract class AbstractC30342EIz {
    public void A00() {
        C0X0 c0x0A0C;
        boolean z;
        if (this instanceof F1U) {
            F1U f1u = (F1U) this;
            if (2 - f1u.f1729$t != 0) {
                return;
            }
            EWJ ewj = (EWJ) f1u.A00;
            C273418w.A0G(ewj.A0A);
            ewj.getContext();
            c0x0A0C = AbstractC22355AkG.A0C(ewj);
            z = false;
        } else {
            if ((this instanceof F1V) || !(this instanceof F1S)) {
                return;
            }
            F1S f1s = (F1S) this;
            c0x0A0C = f1s.A02;
            Fragment fragment = c0x0A0C.A02;
            if (fragment != null) {
                fragment.getContext();
            }
            C273418w.A0G(f1s.A04);
            z = true;
        }
        GF6.A00(c0x0A0C, z);
    }

    public void A01() {
        if (this instanceof F1U) {
            F1U f1u = (F1U) this;
            if (f1u.f1729$t == 0) {
                GL5 gl5 = ((EVe) f1u.A00).A05;
                if (gl5 == null) {
                    C24750yX.A0O("contactsTabUnitLoader");
                    throw C0RU.createAndThrow();
                }
                GL5.A00(gl5).A00.A00.stop();
            }
        }
    }

    public void A02() {
        if (this instanceof F1X) {
            F1X f1x = (F1X) this;
            if (!f1x.A00 && f1x.A01.getBooleanExtra(AbstractC76793hO.A00(629), false)) {
                MontageViewerActivity montageViewerActivity = f1x.A03;
                C48192Aj c48192Aj = (C48192Aj) montageViewerActivity.A00.get();
                FbUserSession fbUserSession = f1x.A02;
                C0X0 c0x0BH4 = montageViewerActivity.BH4();
                C24750yX.A0G(fbUserSession, 0);
                if (((L77) C273418w.A0D(c48192Aj.A07)).A0B()) {
                    C48192Aj.A01(fbUserSession, c48192Aj);
                } else {
                    c48192Aj.A00 = new RunnableC36021HBp(fbUserSession, c48192Aj);
                    C48192Aj.A00(c0x0BH4);
                }
            }
            f1x.A03.finish();
            return;
        }
        if ((this instanceof F1T) || (this instanceof F1W)) {
            AbstractC32589FQn.A00 = false;
            return;
        }
        if (this instanceof F1U) {
            F1U f1u = (F1U) this;
            switch (f1u.f1729$t) {
                case 0:
                    GL5 gl5 = ((EVe) f1u.A00).A05;
                    if (gl5 == null) {
                        C24750yX.A0O("contactsTabUnitLoader");
                        throw C0RU.createAndThrow();
                    }
                    gl5.A01();
                    return;
                case 1:
                    ((MontageArchiveFragment) f1u.A00).A0D = false;
                    return;
                default:
                    return;
            }
        }
    }

    public void A03(FbUserSession fbUserSession, UserKey userKey, String str, Map map) {
        ThreadKey threadKeyA00;
        C1289265n c1289265n;
        String str2 = str;
        if (this instanceof F1W) {
            F1W f1w = (F1W) this;
            C24750yX.A0G(userKey, 0);
            threadKeyA00 = C51S.A00(f1w.A01, userKey);
            if (threadKeyA00 == null) {
                throw AnonymousClass001.A0O();
            }
            if (threadKeyA00.equals(f1w.A00)) {
                return;
            } else {
                c1289265n = f1w.A02;
            }
        } else {
            if (this instanceof F1U) {
                F1U f1u = (F1U) this;
                switch (f1u.f1729$t) {
                    case 1:
                        AbstractC93754aD.A1L(userKey, fbUserSession);
                        MontageArchiveFragment montageArchiveFragment = (MontageArchiveFragment) f1u.A00;
                        ThreadKey threadKeyA002 = C51S.A00(ECH.A0N(montageArchiveFragment.A0H), userKey);
                        if (str == null) {
                            str2 = "";
                        }
                        NavigationTrigger navigationTrigger = new NavigationTrigger(C51R.A9L, null, "messenger_montage_viewer", null, str2, null, null, map, null, false);
                        EnumC28021Bz enumC28021Bz = EnumC28021Bz.A1k;
                        if (threadKeyA002 == null) {
                            C18960nH.A0E(montageArchiveFragment.A0K, "threadKey is null");
                            return;
                        }
                        C141006ie c141006ieA0c = ECG.A0c(threadKeyA002);
                        c141006ieA0c.A09 = navigationTrigger;
                        c141006ieA0c.A02(enumC28021Bz);
                        ThreadViewParams threadViewParams = new ThreadViewParams(c141006ieA0c);
                        C41681s6 c41681s6 = montageArchiveFragment.A06;
                        if (c41681s6 == null) {
                            C24750yX.A0O("componentContext");
                            throw C0RU.createAndThrow();
                        }
                        Intent intentA0E = C18N.A0E(c41681s6.A0C, ThreadViewActivity.class);
                        intentA0E.putExtra("thread_key", threadViewParams.A08);
                        montageArchiveFragment.startActivity(intentA0E);
                        return;
                    case 2:
                        C24750yX.A0G(userKey, 0);
                        EWJ.A04((EWJ) f1u.A00, userKey);
                        return;
                    default:
                        return;
                }
            }
            if (!(this instanceof F1V)) {
                if (this instanceof F1X) {
                    F1X f1x = (F1X) this;
                    f1x.A00 = true;
                    MontageViewerActivity montageViewerActivity = f1x.A03;
                    C1289265n c1289265n2 = (C1289265n) montageViewerActivity.A02.get();
                    ThreadKey threadKeyA0S = ECG.A0S((C51S) montageViewerActivity.A01.get(), userKey);
                    Preconditions.checkNotNull(threadKeyA0S);
                    c1289265n2.A06(threadKeyA0S, "messenger_montage_viewer");
                    return;
                }
                if (this instanceof F1S) {
                    F1S f1s = (F1S) this;
                    AbstractC93754aD.A1L(userKey, fbUserSession);
                    HK9 hk9 = new HK9(fbUserSession, f1s, map, str2, 5);
                    ThreadKey threadKeyA003 = C51S.A00(ECH.A0N(f1s.A08), userKey);
                    if (threadKeyA003 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    Context context = f1s.A00;
                    ((C2BR) C273318u.A05(context, 66826)).A00(context, fbUserSession, userKey).A02(new GkL(1, fbUserSession, f1s, hk9, C273318u.A01(context, 82912), threadKeyA003));
                    return;
                }
                return;
            }
            F1V f1v = (F1V) this;
            if (f1v.f1730$t != 0) {
                return;
            }
            C24750yX.A0G(userKey, 0);
            FZQ fzq = (FZQ) f1v.A01;
            threadKeyA00 = C51S.A00(ECH.A0N(fzq.A03), userKey);
            if (threadKeyA00 == null) {
                throw AnonymousClass001.A0O();
            }
            Object obj = f1v.A00;
            if (obj == null || threadKeyA00.equals(obj)) {
                return;
            } else {
                c1289265n = (C1289265n) fzq.A01.get();
            }
        }
        c1289265n.A05(threadKeyA00, null, EnumC28021Bz.A1k, "messenger_montage_viewer");
    }

    public void A04(String str) {
        TreeBuilderJNI treeBuilderJNI;
        Class<C58462jc> cls;
        Tree result;
        TreeBuilderJNI treeBuilderJNI2;
        if (this instanceof F1U) {
            F1U f1u = (F1U) this;
            if (1 - f1u.f1729$t == 0) {
                C24750yX.A0G(str, 0);
                MontageArchiveFragment montageArchiveFragment = (MontageArchiveFragment) f1u.A00;
                C58462jc c58462jc = montageArchiveFragment.A05;
                if (c58462jc != null) {
                    Object obj = HTY.A01;
                    if (c58462jc.isValidGraphServicesJNIModel()) {
                        cls = C58462jc.class;
                        result = c58462jc.reinterpret(cls, 969972740);
                    } else {
                        if (!(c58462jc instanceof Tree) || !c58462jc.isValidGraphServicesJNIModel() || (treeBuilderJNI = (TreeBuilderJNI) C58482jf.A00().newTreeBuilder("StoryHistoryContainer", C64Z.class, 969972740, c58462jc)) == null) {
                            return;
                        }
                        cls = C58462jc.class;
                        result = treeBuilderJNI.getResult(cls, 969972740);
                    }
                    HT4 ht4 = (HT4) result;
                    if (ht4 != null) {
                        PaginableList paginableListA0E = ht4.A0E("archived_montage_messages_pagination", cls, 133079778);
                        ImmutableList immutableList = paginableListA0E.list;
                        ImmutableList.Builder builder = ImmutableList.builder();
                        C4GG c4ggA0e = C18N.A0e(immutableList);
                        while (c4ggA0e.hasNext()) {
                            HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0e);
                            String strA0m = ht4A0V.A0m();
                            if (strA0m == null || !strA0m.equals(str)) {
                                builder.add((Object) ht4A0V);
                            }
                        }
                        PaginableList paginableListWithMetadata = PaginableList.withMetadata(builder.build(), paginableListA0E);
                        C58462jc c58462jc2 = montageArchiveFragment.A05;
                        if (c58462jc2 == null || !(c58462jc2 instanceof Tree) || !c58462jc2.isValidGraphServicesJNIModel() || (treeBuilderJNI2 = (TreeBuilderJNI) C58482jf.A00().newTreeBuilder("StoryHistoryContainer", C64Z.class, 969972740, c58462jc2)) == null) {
                            return;
                        }
                        treeBuilderJNI2.setPaginableTreeList("archived_montage_messages_pagination", paginableListWithMetadata);
                        Tree result2 = treeBuilderJNI2.getResult(cls, 969972740);
                        HSW hsw = montageArchiveFragment.A04;
                        C06D.A02(hsw);
                        hsw.publishWithFullConsistency(result2);
                    }
                }
            }
        }
    }
}

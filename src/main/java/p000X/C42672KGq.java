package p000X;

import android.content.Context;
import android.os.Bundle;
import android.widget.EditText;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.stickers.generatedstickers.search.GeneratedStickerSearchFragment;
import com.facebook.stickers.keyboardls.stickergrid.StickerGridView;
import com.facebook.stickers.model.Sticker;
import java.util.EnumMap;
import java.util.Set;

/* renamed from: X.KGq */
/* loaded from: classes8.dex */
public final class C42672KGq implements InterfaceC44608KzS {
    public final /* synthetic */ GeneratedStickerSearchFragment A00;

    public C42672KGq(GeneratedStickerSearchFragment generatedStickerSearchFragment) {
        this.A00 = generatedStickerSearchFragment;
    }

    @Override // p000X.InterfaceC44608KzS
    public void BfO() {
    }

    @Override // p000X.InterfaceC44608KzS
    public void BjD() {
    }

    @Override // p000X.InterfaceC44608KzS
    public void CWW(Sticker sticker, int i) {
    }

    @Override // p000X.InterfaceC44608KzS
    public void CWd(Sticker sticker, C5VY c5vy, String str, int i, boolean z) {
        GeneratedStickerSearchFragment generatedStickerSearchFragment = this.A00;
        C41847JqS c41847JqS = (C41847JqS) C273418w.A0D(generatedStickerSearchFragment.A0T);
        ThreadKey threadKey = generatedStickerSearchFragment.A04;
        long j = i;
        String str2 = generatedStickerSearchFragment.A0K;
        if (str2 == null) {
            C24750yX.A0O("promptSessionId");
            throw C0RU.createAndThrow();
        }
        String strA1R = generatedStickerSearchFragment.A1R();
        Boolean boolValueOf = Boolean.valueOf(generatedStickerSearchFragment.A0M);
        String str3 = sticker.A0D;
        Set set = c41847JqS.A01;
        if (set.contains(str3)) {
            return;
        }
        set.add(str3);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c41847JqS.A00), "msg_impression_sticker");
        if (c62112rgA0A.isSampled()) {
            C1BN.A0A();
            AbstractC22363AkO.A1H(c62112rgA0A, str2, j);
            c62112rgA0A.A7f("search_query", strA1R);
            c62112rgA0A.A7f("item_collection_id", sticker.A0F);
            c62112rgA0A.A7f("item_id", str3);
            c62112rgA0A.A5q(EnumC198459Zb.PAIR_AI_GENERATED, "sticker_type");
            AbstractC36441HSw.A0W(c62112rgA0A, boolValueOf, (threadKey == null || threadKey.A15()) ? 0L : threadKey.A0w());
        }
    }

    @Override // p000X.InterfaceC44608KzS
    public void CWf(Sticker sticker, String str, int i) {
        GeneratedStickerSearchFragment generatedStickerSearchFragment = this.A00;
        C41847JqS c41847JqS = (C41847JqS) C273418w.A0D(generatedStickerSearchFragment.A0T);
        String str2 = "fbUserSession";
        if (generatedStickerSearchFragment.A01 != null) {
            ThreadKey threadKey = generatedStickerSearchFragment.A04;
            long j = i;
            String str3 = generatedStickerSearchFragment.A0K;
            if (str3 == null) {
                str2 = "promptSessionId";
            } else {
                String strA00 = ((C208809w7) C273418w.A0D(generatedStickerSearchFragment.A0R)).A00(sticker);
                Boolean boolValueOf = Boolean.valueOf(generatedStickerSearchFragment.A0M);
                Boolean boolValueOf2 = Boolean.valueOf(C174048Ar.A00.A05(sticker));
                C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c41847JqS.A00), AbstractC22351AkC.A00(643));
                if (c62112rgA0A.isSampled()) {
                    AbstractC22363AkO.A1H(c62112rgA0A, str3, j);
                    AbstractC22362AkN.A1H(c62112rgA0A, boolValueOf, str, (threadKey == null || threadKey.A15()) ? 0L : threadKey.A0w());
                    c62112rgA0A.A7f("item_id", sticker.A0D);
                    C41847JqS.A01(c62112rgA0A, threadKey, sticker, strA00);
                    c62112rgA0A.A5N("is_animated", boolValueOf2);
                    c62112rgA0A.Beo();
                }
                HTL htl = (HTL) C273418w.A0D(generatedStickerSearchFragment.A0Q);
                Context contextRequireContext = generatedStickerSearchFragment.requireContext();
                FbUserSession fbUserSession = generatedStickerSearchFragment.A01;
                if (fbUserSession != null) {
                    ThreadKey threadKey2 = generatedStickerSearchFragment.A04;
                    C146426sY c146426sYA1M = htl.A1M(contextRequireContext, fbUserSession, null, null, threadKey2 != null ? threadKey2.A15() : false);
                    EnumMap enumMap = new EnumMap(EnumC146436sZ.class);
                    if (str != null && str.length() != 0) {
                        enumMap.put((EnumMap) EnumC146436sZ.A02, (EnumC146436sZ) new KI4(generatedStickerSearchFragment, str));
                        enumMap.put((EnumMap) EnumC146436sZ.A04, (EnumC146436sZ) new KI3(generatedStickerSearchFragment));
                    }
                    Context contextRequireContext2 = generatedStickerSearchFragment.requireContext();
                    StickerGridView stickerGridView = generatedStickerSearchFragment.A0B;
                    if (stickerGridView == null) {
                        throw AnonymousClass001.A0O();
                    }
                    C33331bj c33331bj = C5NW.A01;
                    MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(generatedStickerSearchFragment.A0P);
                    C24750yX.A0G(migColorSchemeA0o, 0);
                    c146426sYA1M.A03(contextRequireContext2, stickerGridView, null, generatedStickerSearchFragment.getParentFragmentManager(), sticker, new C5NW(migColorSchemeA0o), CKJ.A04, enumMap, new C43383KeV(generatedStickerSearchFragment, sticker, str, i, 2));
                    return;
                }
            }
        }
        C24750yX.A0O(str2);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC44608KzS
    public void CWn(Sticker sticker, C5VY c5vy, Boolean bool, String str, String str2, int i) {
        boolean zA0V = C24750yX.A0V(sticker, c5vy);
        GeneratedStickerSearchFragment generatedStickerSearchFragment = this.A00;
        C41847JqS c41847JqS = (C41847JqS) C273418w.A0D(generatedStickerSearchFragment.A0T);
        String str3 = "fbUserSession";
        if (generatedStickerSearchFragment.A01 != null) {
            ThreadKey threadKey = generatedStickerSearchFragment.A04;
            String str4 = sticker.A0D;
            String str5 = sticker.A0F;
            String str6 = generatedStickerSearchFragment.A0K;
            if (str6 == null) {
                str3 = "promptSessionId";
            } else {
                long j = i;
                String strA1R = generatedStickerSearchFragment.A1R();
                String strA00 = ((C208809w7) C273418w.A0D(generatedStickerSearchFragment.A0R)).A00(sticker);
                Boolean boolValueOf = Boolean.valueOf(generatedStickerSearchFragment.A0M);
                C24750yX.A0J(str4, str5);
                C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c41847JqS.A00), AbstractC165597oP.A00(24));
                if (c62112rgA0A.isSampled()) {
                    AbstractC36435HSq.A1T(c62112rgA0A, str4);
                    c62112rgA0A.A5q(CO5.A03, "send_source");
                    c62112rgA0A.A7f("item_id", str5);
                    c62112rgA0A.A7f("item_collection_id", str6);
                    c62112rgA0A.A6X("absolute_position", Long.valueOf(j));
                    AbstractC93734aB.A1K(AbstractC202359ip.A00(threadKey, zA0V), c62112rgA0A);
                    c62112rgA0A.A7f("format", C41847JqS.A00(strA00));
                    c62112rgA0A.A5q(EnumC198459Zb.PAIR_AI_GENERATED, "sticker_type");
                    c62112rgA0A.A7f("search_query", strA1R);
                    c62112rgA0A.A6X("thread_id", Long.valueOf((threadKey == null || threadKey.A15()) ? 0L : threadKey.A0w()));
                    c62112rgA0A.A0D("is_download");
                    c62112rgA0A.A5N("is_try_again_sticker", boolValueOf);
                    c62112rgA0A.Beo();
                }
                C273418w.A0G(generatedStickerSearchFragment.A0S);
                FbUserSession fbUserSession = generatedStickerSearchFragment.A01;
                if (fbUserSession != null) {
                    C71T.A01(fbUserSession, str4);
                    C0X0 parentFragmentManager = generatedStickerSearchFragment.getParentFragmentManager();
                    Bundle bundleA0G = C18N.A0G();
                    bundleA0G.putParcelable(ECE.A00(679), sticker);
                    bundleA0G.putInt(ECE.A00(681), i);
                    bundleA0G.putString(ECE.A00(682), generatedStickerSearchFragment.A1R());
                    bundleA0G.putBoolean(ECE.A00(680), generatedStickerSearchFragment.A0M);
                    parentFragmentManager.A1P("generated_sticker_search_result", bundleA0G);
                    generatedStickerSearchFragment.A0z();
                    return;
                }
            }
        }
        C24750yX.A0O(str3);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC44608KzS
    public void Clr() {
    }

    @Override // p000X.InterfaceC44608KzS
    public void CmH(EditText editText, InterfaceC44271Kts interfaceC44271Kts) {
    }

    @Override // p000X.InterfaceC44608KzS
    public void DJN(int i) {
    }
}

package p000X;

import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.games.interfaces.GamesStartConfig;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.stickers.generatedstickers.bottomsheet.GeneratedStickerBottomSheetDialogFragment;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.6Vi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C135126Vi implements InterfaceC21980Add {
    public final C273418w A00 = C273518x.A00(68283);
    public final C273418w A01 = C273318u.A00(147995);
    public final LifecycleOwner A02;
    public final InterfaceC141096ir A03;
    public final InterfaceC165037nE A04;
    public final InterfaceC163727kv A05;

    public C135126Vi(LifecycleOwner lifecycleOwner, InterfaceC141096ir interfaceC141096ir, InterfaceC165037nE interfaceC165037nE, InterfaceC163727kv interfaceC163727kv) {
        this.A04 = interfaceC165037nE;
        this.A03 = interfaceC141096ir;
        this.A05 = interfaceC163727kv;
        this.A02 = lifecycleOwner;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x017f, code lost:
    
        r20 = r1.getString(p000X.AnonymousClass000.A00(233));
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v35, types: [X.7US] */
    @Override // p000X.InterfaceC21980Add
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CWX(Context context, C0X0 c0x0, FbUserSession fbUserSession, C181488gO c181488gO, Capabilities capabilities) {
        String string;
        if (capabilities.A00(3)) {
            Message message = c181488gO.A03;
            String str = message.A1w;
            ((C138236df) C1C7.A02(null, fbUserSession, 67155)).A02(EnumC125845w6.A0I, null, message);
            ((C134986Uu) C273418w.A0D(this.A00)).A01(AbstractC10760Rg.A0Z("Click on sticker: ", str));
            C273418w.A0G(this.A01);
            InterfaceC165037nE interfaceC165037nE = this.A04;
            InterfaceC141096ir interfaceC141096ir = this.A03;
            InterfaceC163727kv interfaceC163727kv = this.A05;
            LifecycleOwner lifecycleOwner = this.A02;
            C24750yX.A0G(interfaceC165037nE, 4);
            AbstractC93754aD.A1M(interfaceC141096ir, interfaceC163727kv);
            if (str == null) {
                string = null;
            } else {
                C140916iU c140916iU = (C140916iU) C28231Dh.A01(context, 114980);
                String strA0k = C18O.A0k(C1CO.A08(), 36874037995176215L);
                string = null;
                try {
                    JSONArray jSONArray = new JSONArray(strA0k);
                    int length = jSONArray.length();
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        JSONObject jSONObject = jSONArray.getJSONObject(i);
                        String string2 = jSONObject.getString("sticker_ids");
                        C24750yX.A0F(string2);
                        if (AbstractC18130li.A0V(string2, str, false)) {
                            break;
                        } else {
                            i++;
                        }
                    }
                } catch (Throwable th) {
                    C273418w.A06(c140916iU.A00).softReport("QuicksilverMessengerConfig", AbstractC93744aC.A0v("Failed to parse MobileConfig value sticker_id_game_map with stickerId: %s, infoMap: %s ", Arrays.copyOf(new Object[]{str, strA0k}, 2)), th);
                    string = null;
                }
            }
            EnumC179428c2 enumC179428c2A00 = AbstractC179418c1.A00(c181488gO.A04.A01("avatarNuxType", ""));
            if (string != null && string.length() != 0) {
                String str2 = message.A1f;
                if (str2 != null) {
                    ((HRU) C28231Dh.A01(context, 101016)).DCE(context, new GamesStartConfig(null, message.A0V, null, null, null, null, null, null, null, null, null, null, string, null, AbstractC47194Me2.A00(C0RG.A1O), null, str2, null, null, null, null, true, false));
                    return;
                }
                return;
            }
            if (enumC179428c2A00 != null) {
                ((C27505CwK) AbstractC272018e.A05(82819)).A00(context, c0x0, fbUserSession, enumC179428c2A00, c181488gO);
                if (!enumC179428c2A00.viewStickerPackOnClick) {
                    return;
                }
            } else {
                if (C2A7.A0b(message)) {
                    interfaceC165037nE.DAL(new C6CV(message.A1f, message.A1q));
                    return;
                }
                if (C2A7.A0S(message)) {
                    C146606sq c146606sq = (C146606sq) C272118f.A01(68452);
                    ThreadKey threadKey = message.A0V;
                    if ((!c146606sq.A05(threadKey, capabilities) && !c146606sq.A06(threadKey, capabilities)) || AbstractC93764aE.A1G() || str == null) {
                        return;
                    }
                    MPT mpt = (MPT) AbstractC272018e.A07(context, 131312);
                    String str3 = c181488gO.A0K;
                    GeneratedStickerBottomSheetDialogFragment generatedStickerBottomSheetDialogFragment = new GeneratedStickerBottomSheetDialogFragment();
                    Bundle bundleA0G = C18N.A0G();
                    bundleA0G.putString("STICKER_ID", str);
                    bundleA0G.putString("PROMPT", str3);
                    generatedStickerBottomSheetDialogFragment.setArguments(bundleA0G);
                    generatedStickerBottomSheetDialogFragment.A00 = new O0B(c0x0, lifecycleOwner, fbUserSession, threadKey, interfaceC141096ir, mpt, capabilities);
                    generatedStickerBottomSheetDialogFragment.A1H(c0x0, "GENERATED_STICKER_BOTTOM_SHEET_DIALOG_FRAGMENT_TAG", true);
                    return;
                }
            }
            if (str != null) {
                interfaceC163727kv.DKP(new Object() { // from class: X.7US
                }, str, false);
            }
        }
    }
}

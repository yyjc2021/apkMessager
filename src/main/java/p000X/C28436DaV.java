package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.aibot.getinfo.model.AiBotGetInfoModel;
import com.facebook.xapp.messaging.threadview.messagelist.event.OnMessageListViewPortChanged;
import com.facebook.xapp.messaging.threadview.model.inlineentity.InlineEntityMetadata;
import com.facebook.xapp.messaging.threadview.model.inlineentity.aibot.getinfo.AiBotGetInfoEntity;
import com.facebook.xapp.messaging.threadview.model.inlineentity.intf.InlineEntity;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.DaV, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28436DaV implements InterfaceC30531Og {
    public String A00;
    public final Context A01;
    public final LifecycleOwner A02;
    public final FbUserSession A03;
    public final C273418w A04;
    public final ThreadKey A05;
    public final C113225St A06;
    public final InterfaceC90084Ig A07;

    @NeverInline
    public C28436DaV(Context context, LifecycleOwner lifecycleOwner, FbUserSession fbUserSession, ThreadKey threadKey, InterfaceC90084Ig interfaceC90084Ig) {
        AbstractC22363AkO.A1U(context, threadKey, fbUserSession, interfaceC90084Ig);
        this.A01 = context;
        this.A05 = threadKey;
        this.A03 = fbUserSession;
        this.A07 = interfaceC90084Ig;
        this.A02 = lifecycleOwner;
        this.A04 = AbstractC29061Hl.A02(fbUserSession, 68329);
        this.A06 = (C113225St) C272118f.A01(68529);
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        Object next;
        String string;
        Set setEntrySet;
        AiBotGetInfoEntity aiBotGetInfoEntity;
        String str2;
        String str3;
        C24750yX.A0I(interfaceC872644c, str);
        if (!str.equals("com.facebook.xapp.messaging.threadview.messagelist.event.OnMessageListViewPortChanged")) {
            throw C18P.A0c(str);
        }
        OnMessageListViewPortChanged onMessageListViewPortChanged = (OnMessageListViewPortChanged) interfaceC872644c;
        C24750yX.A0G(onMessageListViewPortChanged, 0);
        List list = onMessageListViewPortChanged.A03;
        int i = onMessageListViewPortChanged.A00;
        int i2 = onMessageListViewPortChanged.A01;
        if (list.isEmpty() || i < 0 || i2 < 0 || i >= list.size() || i2 >= list.size() || i > i2) {
            return;
        }
        List listSubList = list.subList(i, i2 + 1);
        Iterator it = listSubList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            InlineEntityMetadata inlineEntityMetadata = (InlineEntityMetadata) ((InterfaceC164647mX) next).B09(C130016Aa.A00);
            if (inlineEntityMetadata != null && inlineEntityMetadata.A00 != null) {
                break;
            }
        }
        InterfaceC164647mX interfaceC164647mX = (InterfaceC164647mX) next;
        if (interfaceC164647mX != null) {
            InlineEntityMetadata inlineEntityMetadata2 = (InlineEntityMetadata) interfaceC164647mX.B09(C130016Aa.A00);
            Map map = inlineEntityMetadata2 != null ? inlineEntityMetadata2.A00 : null;
            CharSequence charSequenceA00 = AbstractC170677xz.A00(interfaceC164647mX);
            if (charSequenceA00 != null && (string = charSequenceA00.toString()) != null && map != null && (setEntrySet = map.entrySet()) != null) {
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                Iterator it2 = setEntrySet.iterator();
                while (it2.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(it2);
                    Object key = entryA13.getKey();
                    InlineEntity inlineEntity = (InlineEntity) AbstractC12100Xa.A0V((List) entryA13.getValue());
                    if ((inlineEntity instanceof AiBotGetInfoEntity) && (str2 = (aiBotGetInfoEntity = (AiBotGetInfoEntity) inlineEntity).A06) != null && (str3 = aiBotGetInfoEntity.A03) != null) {
                        AbstractC22356AkH.A1V(key, new AiBotGetInfoModel(aiBotGetInfoEntity.A00, aiBotGetInfoEntity.A01, aiBotGetInfoEntity.A02, aiBotGetInfoEntity.A05, str2, str3, aiBotGetInfoEntity.A04), arrayListA0t);
                    }
                }
                C03R c03r = (C03R) AbstractC12100Xa.A0V(arrayListA0t);
                if (c03r != null) {
                    C03R c03r2 = (C03R) c03r.first;
                    Object obj = c03r.second;
                    String strA05 = C24750yX.A05(string, AbstractC22357AkI.A04(c03r2), AbstractC22357AkI.A04(c03r2) + AbstractC22356AkH.A04(c03r2));
                    this.A00 = ((AbstractC187088rA) interfaceC164647mX).A08;
                    ((C144916pb) C273418w.A0D(this.A04)).A04(new BRE(EnumC34131dQ.A40, "ai_lookup_thread", AbstractC10760Rg.A0Z("Learn more about ", strA05), new C43376KeO(obj, this, strA05, 13), C29483DtM.A00, 50));
                }
            }
        }
        String str4 = this.A00;
        if (str4 != null) {
            if (!(listSubList instanceof Collection) || !listSubList.isEmpty()) {
                Iterator it3 = listSubList.iterator();
                while (it3.hasNext()) {
                    if (C24750yX.areEqual(((AbstractC187088rA) ((InterfaceC164647mX) it3.next())).A08, str4)) {
                        return;
                    }
                }
            }
            ((C144916pb) C273418w.A0D(this.A04)).A05("ai_lookup_thread", false);
            this.A00 = null;
        }
    }
}

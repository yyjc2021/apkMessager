package p000X;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.memories.messagecontext.MemoryMessageContext;
import com.facebook.messaging.memories.viewer.activity.MemoryViewerActivity;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.841, reason: invalid class name */
/* loaded from: classes5.dex */
public final class AnonymousClass841 implements InterfaceC22350AkB {
    public static final Set A03;
    public final Context A00;
    public final C273418w A01;
    public final ThreadKey A02;

    static {
        Set setSingleton = Collections.singleton("memory_viewer");
        C24750yX.A0C(setSingleton);
        A03 = setSingleton;
    }

    @NeverInline
    public AnonymousClass841(Context context, ThreadKey threadKey) {
        C18P.A1I(context, threadKey);
        this.A00 = context;
        this.A02 = threadKey;
        this.A01 = C273318u.A01(context, 65552);
    }

    @Override // p000X.InterfaceC22078AfE
    public /* synthetic */ boolean Buz(View view, InterfaceC1519178w interfaceC1519178w, C113955Wf c113955Wf) {
        return AbstractC204309mp.A00(view, interfaceC1519178w, c113955Wf, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v3, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.util.AbstractCollection, java.util.ArrayList] */
    @Override // p000X.InterfaceC22350AkB
    public boolean Bv0(View view, C130906Du c130906Du, C113955Wf c113955Wf) {
        ?? A0t;
        String strOptString;
        ImmutableList immutableListBuild;
        C18P.A1I(c113955Wf, c130906Du);
        if (!A03.contains(c130906Du.A06)) {
            return false;
        }
        C209559xq c209559xq = (C209559xq) AbstractC272018e.A05(69109);
        FbUserSession fbUserSession = C19p.A07;
        AbstractC93754aD.A1E(this.A01);
        c209559xq.A00();
        c209559xq.A02(AbstractC76793hO.A00(453));
        C9IN c9in = (C9IN) c113955Wf.B09(C68S.A00);
        if (c9in == null) {
            return false;
        }
        Context context = this.A00;
        Intent intent = new Intent(context, (Class<?>) MemoryViewerActivity.class);
        intent.putExtra("message_id", ((AbstractC187088rA) c113955Wf).A08);
        intent.putExtra(AbstractC22351AkC.A00(164), c9in.A02);
        intent.putExtra("time_ago_ms", c9in.A03);
        intent.putExtra(ECE.A00(78), c9in.A05);
        intent.putExtra(AbstractC50862Ofx.A00(MinidumpReader.MODULE_FULL_SIZE), c9in.A01);
        intent.putExtra(AbstractC50862Ofx.A00(107), c9in.A00);
        EnumC198379Ys enumC198379Ys = c9in.A04;
        EnumC198219Yb enumC198219YbA01 = AbstractC209829yd.A01(enumC198379Ys != null ? enumC198379Ys.name() : null);
        if (enumC198219YbA01 == null) {
            enumC198219YbA01 = EnumC198219Yb.A04;
        }
        List list = c9in.A06;
        if (list != null) {
            A0t = AnonymousClass001.A0t();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                JSONObject jSONObjectA11 = AbstractC93744aC.A11(it);
                String strA00 = AbstractC93724aA.A00(171);
                if (!jSONObjectA11.isNull(strA00) && (strOptString = jSONObjectA11.optString(strA00)) != null) {
                    long jOptLong = jSONObjectA11.optLong("sender_id");
                    JSONArray jSONArrayOptJSONArray = jSONObjectA11.optJSONArray("reactions");
                    if (jSONArrayOptJSONArray == null) {
                        immutableListBuild = null;
                    } else {
                        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                        int length = jSONArrayOptJSONArray.length();
                        for (int i = 0; i < length; i++) {
                            builderA0x.add((Object) jSONArrayOptJSONArray.optString(i));
                        }
                        immutableListBuild = builderA0x.build();
                    }
                    A0t.add(new MemoryMessageContext(strOptString, "", null, immutableListBuild, jOptLong));
                }
            }
        } else {
            A0t = C17700kr.A00;
        }
        intent.putExtra("template_mode_id", enumC198219YbA01.modeId);
        intent.putParcelableArrayListExtra("template_context_messages", AnonymousClass001.A0v(A0t));
        intent.putExtra(ECE.A00(69), c9in.A07);
        ThreadKey threadKey = this.A02;
        intent.putExtra("xma_threadkey_id", threadKey.A0x());
        intent.putExtra("xma_threadkey_type", ThreadKey.A00(threadKey.A06));
        return AbstractC10200Or.A09(context, intent);
    }
}

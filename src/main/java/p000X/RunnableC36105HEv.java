package p000X;

import com.facebook.messaging.memories.model.MemoryViewModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.HEv, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36105HEv implements Runnable {
    public static final String __redex_internal_original_name = "MemoriesRepository$shareMemoryToSameArmadilloThread$1";
    public final /* synthetic */ MemoryViewModel A00;
    public final /* synthetic */ ThreadKey A01;
    public final /* synthetic */ C37781kC A02;
    public final /* synthetic */ ListenableFuture A03;
    public final /* synthetic */ Function1 A04;

    public RunnableC36105HEv(MemoryViewModel memoryViewModel, ThreadKey threadKey, C37781kC c37781kC, ListenableFuture listenableFuture, Function1 function1) {
        this.A03 = listenableFuture;
        this.A00 = memoryViewModel;
        this.A02 = c37781kC;
        this.A01 = threadKey;
        this.A04 = function1;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        Map map = (Map) ECF.A1D(this.A03);
        MemoryViewModel memoryViewModel = this.A00;
        String str = memoryViewModel.A0B;
        BTO bto = (BTO) map.get(str);
        String str2 = bto != null ? bto.A02 : null;
        BTO bto2 = (BTO) map.get(str);
        String str3 = bto2 != null ? bto2.A01 : null;
        EZU ezu = new EZU();
        ezu.A07(AbstractC93724aA.A00(190), Long.valueOf(AbstractC93734aB.A07(memoryViewModel.A06)));
        ezu.A07("server_id", Long.valueOf(memoryViewModel.A05));
        ezu.A04("is_memory_originating_thread", AnonymousClass001.A0K());
        EnumC198379Ys enumC198379YsA00 = AbstractC202599jG.A00(memoryViewModel.A03);
        if (enumC198379YsA00 != null) {
            ezu.A03(enumC198379YsA00, "memory_template_type");
        }
        if (enumC198379YsA00 == EnumC198379Ys.MESSAGES) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator it = memoryViewModel.A0K.iterator();
            while (it.hasNext()) {
                EEM.A01(arrayListA0t, it);
            }
            ezu.A06("memory_context_messages", arrayListA0t);
        }
        EZX ezx = new EZX();
        EZW ezw = new EZW();
        JSONObject jSONObject = ezu.A00;
        try {
            jSONObject.put("__typename", "XMSGXmaMemoriesTemplateData");
        } catch (JSONException unused) {
        }
        try {
            AbstractC93734aB.A1O(ezw, jSONObject, "custom_template_data");
        } catch (JSONException unused2) {
        }
        EZZ.A02(ezw, ezx);
        ezx.A03(EnumC138776ej.SINGLE, "layout_type");
        C5XE c5xe = new C5XE(ezx.A00);
        this.A02.A0E(null, c5xe, new ECr(this.A04, 48), null, null, Integer.valueOf(memoryViewModel.A01), Integer.valueOf(memoryViewModel.A02), "fb-messenger://memories/viewer", null, null, null, null, null, str2, str3, "memories_viewer", 3015, this.A01.A01);
    }
}

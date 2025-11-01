package p000X;

import android.graphics.Bitmap;
import com.facebook.messaging.memories.share.MemoryShareMetadata;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class HFW implements Runnable {
    public static final String __redex_internal_original_name = "MsysAdvancedCryptoMemoriesForwardHelper$sendMemoriesAttachmentMessage$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ Message A01;
    public final /* synthetic */ C27339Csy A02;
    public final /* synthetic */ MediaResource A03;
    public final /* synthetic */ ListenableFuture A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ List A08;

    public HFW(Message message, C27339Csy c27339Csy, MediaResource mediaResource, ListenableFuture listenableFuture, String str, String str2, String str3, List list, int i) {
        this.A04 = listenableFuture;
        this.A05 = str;
        this.A03 = mediaResource;
        this.A00 = i;
        this.A02 = c27339Csy;
        this.A01 = message;
        this.A08 = list;
        this.A07 = str2;
        this.A06 = str3;
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x006f  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() throws JSONException {
        boolean z;
        Integer numValueOf;
        Integer numValueOf2;
        Integer num;
        Long lA0k;
        Map map = (Map) ECF.A1D(this.A04);
        String str = this.A05;
        BTO bto = (BTO) map.get(str);
        String str2 = bto != null ? bto.A02 : null;
        BTO bto2 = (BTO) map.get(str);
        String str3 = bto2 != null ? bto2.A01 : null;
        BTO bto3 = (BTO) map.get(str);
        Bitmap bitmap = bto3 != null ? (Bitmap) bto3.A00 : null;
        MediaResource mediaResource = this.A03;
        MemoryShareMetadata memoryShareMetadata = mediaResource.A0I;
        EZU ezu = new EZU();
        Message message = this.A01;
        ezu.A07(AbstractC93724aA.A00(190), memoryShareMetadata != null ? Long.valueOf(memoryShareMetadata.A00) : null);
        ezu.A07("server_id", memoryShareMetadata != null ? Long.valueOf(memoryShareMetadata.A01) : null);
        ThreadKey threadKey = message.A0V;
        if (threadKey == null || (lA0k = AbstractC22356AkH.A0k(threadKey)) == null) {
            z = false;
        } else {
            ThreadKey threadKey2 = mediaResource.A0K;
            z = true;
            if (!lA0k.equals(threadKey2 != null ? AbstractC22356AkH.A0k(threadKey2) : null)) {
            }
        }
        ezu.A04("is_memory_originating_thread", Boolean.valueOf(z));
        EnumC198379Ys enumC198379YsA00 = AbstractC202599jG.A00((memoryShareMetadata == null || (num = memoryShareMetadata.A02) == null) ? -1 : num.intValue());
        if (enumC198379YsA00 != null) {
            ezu.A03(enumC198379YsA00, "memory_template_type");
        }
        if (memoryShareMetadata != null && enumC198379YsA00 == EnumC198379Ys.MESSAGES) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            List listA00 = memoryShareMetadata.A05;
            if (!z) {
                listA00 = GF4.A00(listA00);
            }
            Iterator it = listA00.iterator();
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
        int i = this.A00;
        C27339Csy c27339Csy = this.A02;
        if (i <= 0) {
            String str4 = this.A06;
            C37781kC c37781kC = (C37781kC) C273418w.A0D(c27339Csy.A03);
            if (threadKey == null) {
                throw AnonymousClass001.A0O();
            }
            long j = threadKey.A01;
            Integer numValueOf3 = null;
            if (bitmap != null) {
                numValueOf = Integer.valueOf(bitmap.getHeight());
                numValueOf3 = Integer.valueOf(bitmap.getWidth());
            } else {
                numValueOf = null;
            }
            c37781kC.A0E(c27339Csy.A04.A00(C2A7.A04(message)), c5xe, GyM.A00, null, null, numValueOf, numValueOf3, "fb-messenger://memories/viewer", null, null, null, null, null, str2, str3, str4, 3015, j);
            return;
        }
        String str5 = this.A07;
        String str6 = this.A06;
        C37781kC c37781kC2 = (C37781kC) C273418w.A0D(c27339Csy.A03);
        if (threadKey == null) {
            throw AnonymousClass001.A0O();
        }
        long j2 = threadKey.A01;
        C113765Vi c113765ViA00 = c27339Csy.A04.A00(C2A7.A04(message));
        Integer numValueOf4 = null;
        if (bitmap != null) {
            numValueOf2 = Integer.valueOf(bitmap.getHeight());
            numValueOf4 = Integer.valueOf(bitmap.getWidth());
        } else {
            numValueOf2 = null;
        }
        GyN gyN = GyN.A00;
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c37781kC2, 0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rA0P);
        int iA00 = AbstractC62092re.A00(gyN, c1070751eA07, "runTamClientXmaShareWithText");
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rA0P, new C59106TiJ(c113765ViA00, c5xe, c1070751eA07, c37781kC2, numValueOf2, numValueOf4, str5, null, "fb-messenger://memories/viewer", null, null, str2, str3, str6, iA00, i, 3015, j2), false), iA00);
    }
}

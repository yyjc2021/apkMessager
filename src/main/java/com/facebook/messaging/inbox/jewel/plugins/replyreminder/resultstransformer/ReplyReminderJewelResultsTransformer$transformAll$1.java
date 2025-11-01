package com.facebook.messaging.inbox.jewel.plugins.replyreminder.resultstransformer;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.json.JsonLiteral;
import kotlinx.serialization.json.JsonObject;
import org.json.JSONException;
import p000X.AbstractC51127Okb;
import p000X.AnonymousClass001;
import p000X.BRZ;
import p000X.C05A;
import p000X.C0AK;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C158057bA;
import p000X.C186448q1;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C5qI;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC93374Yx;

/* loaded from: classes4.dex */
public final class ReplyReminderJewelResultsTransformer$transformAll$1 implements InterfaceC93374Yx {
    public final /* synthetic */ ReplyReminderJewelResultsTransformer A00;
    public final /* synthetic */ List A01;

    public ReplyReminderJewelResultsTransformer$transformAll$1(ReplyReminderJewelResultsTransformer replyReminderJewelResultsTransformer, List list) {
        this.A00 = replyReminderJewelResultsTransformer;
        this.A01 = list;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00c2  */
    @Override // p000X.InterfaceC93374Yx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object DFa(InterfaceC09350Kg interfaceC09350Kg) throws JSONException {
        C186448q1 c186448q1;
        ReplyReminderJewelResultsTransformer$transformAll$1 replyReminderJewelResultsTransformer$transformAll$1;
        if (C186448q1.A00(8, interfaceC09350Kg)) {
            c186448q1 = (C186448q1) interfaceC09350Kg;
            int i = c186448q1.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c186448q1.A00 = i - Integer.MIN_VALUE;
            } else {
                c186448q1 = new C186448q1(this, interfaceC09350Kg, 8);
            }
        }
        Object objA00 = c186448q1.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c186448q1.A00;
        if (i2 == 0) {
            if (objA00 instanceof C0AK) {
                C0AX.A01(objA00);
            }
            ReplyReminderJewelContentResolver replyReminderJewelContentResolver = (ReplyReminderJewelContentResolver) this.A00.A00.A00.get();
            List list = this.A01;
            c186448q1.A01 = this;
            c186448q1.A00 = 1;
            objA00 = replyReminderJewelContentResolver.A00(list, c186448q1);
            if (objA00 == c0ay) {
                return c0ay;
            }
            replyReminderJewelResultsTransformer$transformAll$1 = this;
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            replyReminderJewelResultsTransformer$transformAll$1 = (ReplyReminderJewelResultsTransformer$transformAll$1) c186448q1.A01;
            C0AX.A01(objA00);
        }
        Map map = (Map) objA00;
        Iterator it = replyReminderJewelResultsTransformer$transformAll$1.A01.iterator();
        while (it.hasNext()) {
            C5qI c5qI = (C5qI) it.next();
            ReplyReminderJewelResultsTransformer replyReminderJewelResultsTransformer = replyReminderJewelResultsTransformer$transformAll$1.A00;
            if (C24750yX.areEqual(c5qI.A04, "msgr_e2ee_message_reminder")) {
                BRZ brz = (BRZ) map.get(c5qI.A01("sender_fbid"));
                if (brz != null) {
                    String str = brz.A02;
                    C24750yX.A0G(str, 0);
                    c5qI.A05 = str;
                    String str2 = brz.A00;
                    C24750yX.A0G(str2, 0);
                    c5qI.A03 = str2;
                    String str3 = brz.A01;
                    C24750yX.A0G(str3, 2);
                    JsonObject jsonObjectA01 = C158057bA.A01(c5qI);
                    LinkedHashMap linkedHashMapA10 = C18N.A10();
                    SerialDescriptor serialDescriptor = AbstractC51127Okb.A00;
                    linkedHashMapA10.put("thread_pk", new JsonLiteral(str3, true));
                    c5qI.A02 = new JsonObject(C05A.A05(jsonObjectA01, new JsonObject(linkedHashMapA10))).toString();
                } else {
                    replyReminderJewelResultsTransformer.A01.A00(c5qI);
                    it.remove();
                }
            }
        }
        return C0Es.A00;
    }
}

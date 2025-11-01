package p000X;

import android.net.Uri;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.google.common.collect.ImmutableList;
import java.util.Set;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementSerializer;
import kotlinx.serialization.json.JsonObject;

/* renamed from: X.6RY, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6RY implements InterfaceC163167k0 {
    public static final C6RY A00 = new C6RY();
    public static final Set A01 = AbstractC061004r.A0G(new Integer[]{1, 6, 3});

    @Override // p000X.InterfaceC163167k0
    public /* bridge */ /* synthetic */ AbstractC187598s8 A4n(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, C6D4 c6d4, int i) {
        String strBA8;
        Uri uriA05;
        String string;
        JsonElement jsonElement;
        JsonElement jsonElement2;
        String strA00;
        Integer numA0e;
        C24750yX.A0G(interfaceC165077nI, 1);
        C118365ha c118365ha = null;
        if (AbstractC12100Xa.A15(A01, interfaceC165077nI.B9x(i)) && (strBA8 = interfaceC165077nI.BA8(i)) != null && (uriA05 = AbstractC93754aD.A0f().A05(interfaceC165077nI, i)) != null && (string = uriA05.toString()) != null) {
            c118365ha = new C118365ha();
            C130776Dg c130776Dg = new C130776Dg();
            c130776Dg.A0D = strBA8;
            String strBA3 = interfaceC165077nI.BA3(i);
            c130776Dg.A0K = strBA3 != null ? AbstractC18130li.A0V(strBA3, "gif", false) : false;
            String strBA32 = interfaceC165077nI.BA3(i);
            if (strBA32 == null) {
                strBA32 = "";
            }
            c130776Dg.A0F = strBA32;
            c130776Dg.A0G = string;
            Integer numB9z = interfaceC165077nI.B9z(i);
            c130776Dg.A01 = numB9z != null ? numB9z.intValue() : 0;
            Integer numBA0 = interfaceC165077nI.BA0(i);
            c130776Dg.A02 = numBA0 != null ? numBA0.intValue() : 0;
            c130776Dg.A0H = string;
            Integer numB9z2 = interfaceC165077nI.B9z(i);
            c130776Dg.A03 = numB9z2 != null ? numB9z2.intValue() : 0;
            Integer numBA02 = interfaceC165077nI.BA0(i);
            c130776Dg.A04 = numBA02 != null ? numBA02.intValue() : 0;
            String strB9v = interfaceC165077nI.B9v(i);
            if (strB9v != null && strB9v.length() != 0) {
                try {
                    jsonElement = (JsonElement) C5I4.A03.A00(strB9v, JsonElementSerializer.A00);
                } catch (C79363mS unused) {
                    jsonElement = null;
                }
                if ((jsonElement instanceof JsonObject) && (jsonElement2 = (JsonElement) ((JsonObject) jsonElement).get("intervention_type")) != null && (strA00 = AbstractC51127Okb.A07(jsonElement2).A00()) != null && (numA0e = AbstractC18180ln.A0e(strA00)) != null) {
                    c130776Dg.A00 = numA0e.intValue();
                }
            }
            ImmutableList immutableListM411of = ImmutableList.m411of((Object) new Photo(c130776Dg));
            C24750yX.A0C(immutableListM411of);
            c118365ha.A00 = immutableListM411of;
        }
        return c118365ha;
    }
}

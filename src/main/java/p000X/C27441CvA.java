package p000X;

import com.google.common.collect.ImmutableList;
import org.json.JSONArray;
import org.json.JSONException;

/* renamed from: X.CvA */
/* loaded from: classes6.dex */
public final class C27441CvA {
    public final C0M4 A00 = C271818c.A00(65727);

    public ImmutableList A00(String str) {
        if (str == null) {
            return ImmutableList.m410of();
        }
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                builderA0x.add((Object) Long.valueOf(jSONArray.getLong(i)));
            }
        } catch (JSONException e) {
            e.printStackTrace();
            ((C0NH) this.A00.get()).DBI("DbParticipantIdListSerialization", AbstractC10760Rg.A0Z("deserializeParticipantIds: Exception while parsing JSON participant Ids ]", e.toString()));
        }
        return builderA0x.build();
    }
}

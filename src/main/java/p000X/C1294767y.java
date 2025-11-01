package p000X;

import com.facebook.xapp.messaging.threadview.model.photo.Photo;

/* renamed from: X.67y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1294767y implements InterfaceC163167k0 {
    public static final C1294767y A00 = new C1294767y();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC163167k0
    public /* bridge */ /* synthetic */ AbstractC187598s8 A4n(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, C6D4 c6d4, int i) {
        int iIntValue;
        C24750yX.A0G(c186328po, 0);
        C24750yX.A0G(interfaceC165077nI, 1);
        C24750yX.A0G(c6d4, 4);
        Photo photo = null;
        if (c6dj != 0) {
            ECS ecs = (ECS) c6dj;
            if (ecs.mResultSet.getCount() != 0) {
                int iAZp = c6dj.AZp(0);
                Integer numBPX = c6dj.BPX();
                if (iAZp == 7 && numBPX != null && ((iIntValue = numBPX.intValue()) == 2001 || iIntValue == 2006 || iIntValue == 2003 || iIntValue == 2002)) {
                    String string = ecs.mResultSet.getString(0, 29);
                    Boolean nullableBoolean = ecs.mResultSet.getNullableBoolean(0, 181);
                    C7AN c7an = new C7AN();
                    Long nullableLong = ecs.mResultSet.getNullableLong(0, 157);
                    String string2 = nullableLong != null ? nullableLong.toString() : null;
                    if (string2 == null) {
                        string2 = "";
                    }
                    c7an.A08 = string2;
                    c7an.A0A = false;
                    c7an.A04 = c6dj.AjB();
                    String string3 = ecs.mResultSet.getString(0, 183);
                    if (!C24750yX.areEqual(nullableBoolean, true)) {
                        string3 = null;
                    }
                    c7an.A05 = string3;
                    String string4 = ecs.mResultSet.getString(0, 182);
                    if (!C24750yX.areEqual(nullableBoolean, true)) {
                        string4 = null;
                    }
                    c7an.A06 = string4;
                    Integer num = C0RG.A0C;
                    C24750yX.A0G(num, 0);
                    c7an.A02 = num;
                    Long nullableLong2 = ecs.mResultSet.getNullableLong(0, 28);
                    c7an.A00 = nullableLong2 != null ? nullableLong2.longValue() : 0L;
                    C130776Dg c130776DgA00 = C6DO.A00(c6dj, new C6DP(), null, 0, false);
                    if (c130776DgA00 != null) {
                        c130776DgA00.A0F = string == null ? "image/*" : string;
                        c130776DgA00.A0K = C24750yX.areEqual(string, "image/gif");
                        photo = new Photo(c130776DgA00);
                    }
                    c7an.A01 = photo;
                    c7an.A07 = "";
                    return c7an;
                }
            }
        }
        return null;
    }
}

package p000X;

import com.facebook.xapp.messaging.threadview.model.photo.Photo;

/* renamed from: X.67x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1294667x implements InterfaceC163167k0 {
    public static final C1294667x A00 = new C1294667x();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC163167k0
    public /* bridge */ /* synthetic */ AbstractC187598s8 A4n(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, C6D4 c6d4, int i) {
        Long nullableLong;
        String string;
        if (c6dj == 0) {
            return null;
        }
        ECS ecs = (ECS) c6dj;
        if (ecs.mResultSet.getCount() != 1) {
            return null;
        }
        int iAZp = c6dj.AZp(0);
        Integer numBPX = c6dj.BPX();
        if (numBPX == null || numBPX.intValue() != 3013 || iAZp != 7 || (nullableLong = ecs.mResultSet.getNullableLong(0, 157)) == null || (string = nullableLong.toString()) == null) {
            return null;
        }
        String string2 = ecs.mResultSet.getString(0, 29);
        C130776Dg c130776DgA00 = C6DO.A00(c6dj, new C6DP(), null, 0, false);
        if (c130776DgA00 == null) {
            return null;
        }
        c130776DgA00.A0F = string2 == null ? "image/*" : string2;
        c130776DgA00.A0K = C24750yX.areEqual(string2, "image/gif");
        Photo photo = new Photo(c130776DgA00);
        C198009Wt c198009Wt = new C198009Wt();
        c198009Wt.A01 = string;
        c198009Wt.A00 = photo;
        return c198009Wt;
    }
}

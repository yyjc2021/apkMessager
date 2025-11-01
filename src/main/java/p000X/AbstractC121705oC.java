package p000X;

import android.content.Context;
import android.content.res.TypedArray;
import com.google.common.base.Preconditions;

@Deprecated
/* renamed from: X.5oC */
/* loaded from: classes4.dex */
public abstract class AbstractC121705oC {
    public static C53622aC A00(Context context, TypedArray typedArray) {
        C53612aB c53612aB = C53612aB.A0C;
        C53622aC c53622aC = new C53622aC();
        Integer num = C0RG.A00(3)[typedArray.getInteger(3, 0)];
        if (num == null) {
            Preconditions.checkNotNull(num);
            throw C0RU.createAndThrow();
        }
        c53622aC.A08 = num;
        c53622aC.A00 = typedArray.getColor(1, 0);
        c53622aC.A03 = typedArray.getDimensionPixelSize(4, 0);
        c53622aC.A04 = typedArray.getDimensionPixelSize(5, 0);
        c53622aC.A01 = typedArray.getDimensionPixelSize(2, -1);
        c53622aC.A00(EnumC51172Oe.A0C, typedArray.getResourceId(11, 0));
        c53622aC.A00(EnumC51172Oe.A0P, typedArray.getResourceId(24, 0));
        c53622aC.A00(EnumC51172Oe.A0j, typedArray.getResourceId(34, 0));
        c53622aC.A00(EnumC51172Oe.A0c, typedArray.getResourceId(31, 0));
        c53622aC.A00(EnumC51172Oe.A0R, typedArray.getResourceId(23, 0));
        c53622aC.A00(EnumC51172Oe.A0S, typedArray.getResourceId(25, 0));
        c53622aC.A00(EnumC51172Oe.A03, typedArray.getResourceId(7, 0));
        c53622aC.A00(EnumC51172Oe.A0Y, typedArray.getResourceId(30, 0));
        c53622aC.A00(EnumC51172Oe.A0f, typedArray.getResourceId(32, 0));
        c53622aC.A00(EnumC51172Oe.A0l, typedArray.getResourceId(36, 0));
        c53622aC.A00(EnumC51172Oe.A0B, typedArray.getResourceId(9, 0));
        c53622aC.A00(EnumC51172Oe.A0A, typedArray.getResourceId(8, 0));
        c53622aC.A00(EnumC51172Oe.A01, typedArray.getResourceId(0, 0));
        c53622aC.A00(EnumC51172Oe.A0H, typedArray.getResourceId(16, 0));
        c53622aC.A00(EnumC51172Oe.A0I, typedArray.getResourceId(17, 0));
        c53622aC.A00(EnumC51172Oe.A0Q, typedArray.getResourceId(22, 0));
        c53622aC.A00(EnumC51172Oe.A0D, typedArray.getResourceId(10, 0));
        c53622aC.A00(EnumC51172Oe.A0L, typedArray.getResourceId(19, 0));
        c53622aC.A00(EnumC51172Oe.A0V, typedArray.getResourceId(29, 0));
        c53622aC.A00(EnumC51172Oe.A0M, typedArray.getResourceId(21, 0));
        c53622aC.A00(EnumC51172Oe.A0K, typedArray.getResourceId(18, 0));
        c53622aC.A00(EnumC51172Oe.A0g, typedArray.getResourceId(33, 0));
        c53622aC.A00(EnumC51172Oe.A0U, typedArray.getResourceId(26, 0));
        c53622aC.A00(EnumC51172Oe.A0X, typedArray.getResourceId(28, 0));
        c53622aC.A00(EnumC51172Oe.A0W, typedArray.getResourceId(27, 0));
        c53622aC.A00(EnumC51172Oe.A0F, typedArray.getResourceId(14, 0));
        c53622aC.A00(EnumC51172Oe.A0G, typedArray.getResourceId(15, 0));
        c53622aC.A00(EnumC51172Oe.A0E, typedArray.getResourceId(13, 0));
        EnumC51172Oe enumC51172Oe = EnumC51172Oe.A0n;
        int resourceId = typedArray.getResourceId(39, 0);
        EnumC41571rt enumC41571rt = EnumC41571rt.A0J;
        C41611rx c41611rx = C41601rw.A02;
        C79803nG c79803nG = new C79803nG(resourceId, c41611rx.A03(context, enumC41571rt), 0);
        C51192Og c51192Og = c53622aC.A0B;
        c51192Og.put(enumC51172Oe, c79803nG);
        c51192Og.put(EnumC51172Oe.A0o, new C79803nG(typedArray.getResourceId(38, 0), c41611rx.A03(context, EnumC41571rt.A2S), 0));
        c51192Og.put(EnumC51172Oe.A0m, new C79803nG(typedArray.getResourceId(37, 0), c41611rx.A03(context, EnumC41571rt.A18), c53622aC.A01));
        c53622aC.A00(EnumC51172Oe.A0k, typedArray.getResourceId(35, 0));
        return c53622aC;
    }
}

package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.messaging.montage.forked.viewer.model.LightWeightReactionModel;
import com.facebook.messaging.montage.forked.viewer.model.ReactionStickerModel;
import com.google.common.collect.ImmutableList;

/* renamed from: X.GdE */
/* loaded from: classes7.dex */
public final class C34660GdE implements CallerContextable {
    public static final CallerContext A04 = CallerContext.A06(C34660GdE.class);
    public static final String __redex_internal_original_name = "PopupDrawableHelper";
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;

    public final ImmutableList A00(ImmutableList immutableList, ImmutableList immutableList2) {
        int i;
        ImmutableList immutableListSubList = immutableList2;
        ImmutableList.Builder builder = ImmutableList.builder();
        if (immutableList.isEmpty()) {
            i = 0;
        } else {
            C4GG c4ggA0e = C18N.A0e(immutableList);
            i = 0;
            while (c4ggA0e.hasNext()) {
                String str = ((ReactionStickerModel) c4ggA0e.next()).A01;
                C24750yX.A0C(str);
                Object objAK9 = C1075053c.A01().AK9(null);
                C24750yX.A0K(objAK9, AbstractC22351AkC.A00(4));
                C7n7 c7n7 = (C7n7) objAK9;
                C53G c53gA0E = AbstractC165607oQ.A0E();
                Uri uriA04 = null;
                try {
                    uriA04 = C0C4.A04(str);
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                C64U c64u = new C64U(C18N.A0F((Context) C273418w.A0D(this.A01)), c7n7, null, c53gA0E, C5LL.A01(uriA04, null), A04);
                C64W.A00(c64u);
                Object obj = c64u.A05;
                C24750yX.A0K(obj, C18M.A00(1917));
                Drawable drawable = (Drawable) obj;
                if (drawable != null) {
                    C273418w.A0G(this.A03);
                    builder.add((Object) new C23023Avc(drawable));
                    i++;
                }
            }
        }
        if (immutableList2 != null) {
            if (immutableListSubList.size() + i > 6) {
                immutableListSubList = immutableListSubList.subList(immutableListSubList.size() - (6 - i), immutableListSubList.size());
                C24750yX.A0F(immutableListSubList);
            }
            C4GG c4ggA0e2 = C18N.A0e(immutableListSubList);
            while (c4ggA0e2.hasNext()) {
                Drawable drawableAlc = AbstractC165627oS.A0y(this.A02).Alc(((LightWeightReactionModel) c4ggA0e2.next()).A02, 0);
                if (drawableAlc != null) {
                    drawableAlc.setBounds(0, 0, 1, 1);
                    C273418w.A0G(this.A03);
                    builder.add((Object) new C23023Avc(drawableAlc));
                }
            }
        }
        return C1C4.A01(builder);
    }
}

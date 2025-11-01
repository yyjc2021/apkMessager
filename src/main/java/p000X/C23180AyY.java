package p000X;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapAudience;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapAudienceList;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* renamed from: X.AyY, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23180AyY extends AbstractC56454S8e {
    public static final CallerContext A06 = CallerContext.A0B("MsgrQuicksnapComposerCaptureButtonsAdapter");
    public int A00;
    public RecyclerView A01;
    public FbUserSession A02;
    public C273418w A03;
    public Function2 A04;
    public Function2 A05;

    public static final void A00(View view, Function0 function0) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "scaleX", 1.0f, 0.8f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "scaleY", 1.0f, 0.8f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, "scaleX", 0.8f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view, "scaleY", 0.8f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        animatorSet.setDuration(150L);
        animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(objectAnimatorOfFloat3, objectAnimatorOfFloat4);
        animatorSet2.setDuration(150L);
        animatorSet2.setInterpolator(new AccelerateDecelerateInterpolator());
        animatorSet.addListener(new DBF(animatorSet2, function0, 4));
        C0ID.A00(animatorSet);
    }

    public final void A0J(boolean z) {
        int itemCount;
        FbSharedPreferences fbSharedPreferencesA0W = C18P.A0W();
        C28051Cd c28051CdA00 = ((C29071Hm) AbstractC29061Hl.A06(this.A02, 131496)).A00("quicksnap_capture_selection");
        if (z) {
            itemCount = getItemCount() - 1;
            if (itemCount < 1) {
                itemCount = 1;
            }
        } else {
            itemCount = this.A00;
        }
        C48c c48cEdit = fbSharedPreferencesA0W.edit();
        c48cEdit.Ck8(c28051CdA00, itemCount);
        c48cEdit.commit();
    }

    @Override // p000X.C4K7
    public void Bpl(RecyclerView recyclerView) {
        C24750yX.A0G(recyclerView, 0);
        this.A01 = recyclerView;
        recyclerView.post(new RunnableC28627DeC(recyclerView));
        recyclerView.A1J(new C22862Asu(this, 12));
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ void Bro(C44C c44c, int i) {
        Drawable drawable;
        Uri uriA04;
        ImageView imageView;
        Context context;
        Context context2;
        int i2;
        C23215Az7 c23215Az7 = (C23215Az7) c44c;
        C24750yX.A0G(c23215Az7, 0);
        MsgrQuicksnapAudienceList msgrQuicksnapAudienceList = (MsgrQuicksnapAudienceList) ((AbstractC56454S8e) this).A00.A02.get(i);
        C24750yX.A0F(msgrQuicksnapAudienceList);
        C24750yX.A0G(msgrQuicksnapAudienceList, 0);
        if (C24750yX.areEqual(msgrQuicksnapAudienceList.A02, AbstractC26484CeJ.A00(C0RG.A00))) {
            imageView = c23215Az7.A00;
            C23180AyY c23180AyY = c23215Az7.A02;
            imageView.setImageResource(AbstractC165617oR.A0D(c23180AyY.A03).A04(EnumC34131dQ.A1c));
            imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            imageView.setColorFilter(-16777216);
            RecyclerView recyclerView = c23180AyY.A01;
            if (recyclerView != null && (context2 = recyclerView.getContext()) != null) {
                i2 = C01903.msgr_quicksnap_practice_round_button_background;
                drawable = context2.getDrawable(i2);
            }
            drawable = null;
        } else {
            if (!C24750yX.areEqual(msgrQuicksnapAudienceList.A02, AbstractC26484CeJ.A00(C0RG.A01))) {
                if (msgrQuicksnapAudienceList.A05) {
                    String str = msgrQuicksnapAudienceList.A01;
                    if (str != null) {
                        try {
                            C0C4.A04(str);
                        } catch (SecurityException unused) {
                        }
                    }
                    ImageView imageView2 = c23215Az7.A00;
                    imageView2.setVisibility(0);
                    c23215Az7.A01.setVisibility(8);
                    C23180AyY c23180AyY2 = c23215Az7.A02;
                    imageView2.setImageResource(AbstractC165617oR.A0D(c23180AyY2.A03).A04(EnumC34131dQ.A73));
                    imageView2.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    imageView2.setColorFilter(-1);
                    RecyclerView recyclerView2 = c23180AyY2.A01;
                    imageView2.setBackground((recyclerView2 == null || (context = recyclerView2.getContext()) == null) ? null : context.getDrawable(C01903.msgr_quicksnap_close_friends_button_background));
                } else if (msgrQuicksnapAudienceList.A04.size() == 1) {
                    String str2 = ((MsgrQuicksnapAudience) msgrQuicksnapAudienceList.A04.get(0)).A02;
                    drawable = null;
                    if (str2 != null) {
                        try {
                            uriA04 = C0C4.A04(str2);
                        } catch (SecurityException unused2) {
                            uriA04 = null;
                        }
                    } else {
                        uriA04 = null;
                    }
                    C53F c53fA0G = AbstractC22352AkD.A0G(AbstractC22364AkP.A0F());
                    if (uriA04 != null) {
                        ImageView imageView3 = c23215Az7.A00;
                        CallerContext callerContext = A06;
                        C24750yX.A0C(callerContext);
                        C24750yX.A0G(imageView3, 0);
                        AbstractC1286864n.A01(uriA04, imageView3, c53fA0G, callerContext);
                    }
                    imageView = c23215Az7.A00;
                    imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    imageView.setColorFilter(0);
                } else {
                    TextView textView = c23215Az7.A01;
                    String str3 = msgrQuicksnapAudienceList.A00;
                    textView.setText(str3);
                    c23215Az7.A00.setVisibility(8);
                    textView.setVisibility(0);
                    if (textView.getBackground() == null) {
                        textView.setBackground(AbstractC22358AkJ.A0G());
                    }
                    Map map = D2V.A01;
                    LinkedHashMap linkedHashMapA10 = C18N.A10();
                    Iterator itA12 = AnonymousClass001.A12(map);
                    while (itA12.hasNext()) {
                        Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                        AbstractC165637oT.A1R(str3, linkedHashMapA10, entryA13, (Set) entryA13.getKey());
                    }
                    Number number = (Number) AbstractC12100Xa.A0O(linkedHashMapA10.values());
                    int iIntValue = number != null ? number.intValue() : -1;
                    Drawable background = textView.getBackground();
                    C24750yX.A0K(background, "null cannot be cast to non-null type android.graphics.drawable.ShapeDrawable");
                    ((ShapeDrawable) background).getPaint().setColor(iIntValue);
                }
                View view = c23215Az7.A0I;
                View viewA0G = AbstractC22353AkE.A0G(view, R.id._name_removed__res_0x7f0b079f);
                View viewA0G2 = AbstractC22353AkE.A0G(view, R.id._name_removed__res_0x7f0b0a2a);
                viewA0G.setOnClickListener(new ViewOnClickListenerC27921DEu(i, 1, viewA0G, this, msgrQuicksnapAudienceList));
                viewA0G2.setOnClickListener(new ViewOnClickListenerC27921DEu(i, 1, viewA0G2, this, msgrQuicksnapAudienceList));
            }
            imageView = c23215Az7.A00;
            C23180AyY c23180AyY3 = c23215Az7.A02;
            imageView.setImageResource(AbstractC165617oR.A0D(c23180AyY3.A03).A04(EnumC34131dQ.A3i));
            imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            imageView.setColorFilter(-1);
            RecyclerView recyclerView3 = c23180AyY3.A01;
            if (recyclerView3 != null && (context2 = recyclerView3.getContext()) != null) {
                i2 = C01903.msgr_quicksnap_creation_pog_background;
                drawable = context2.getDrawable(i2);
            }
            drawable = null;
        }
        imageView.setBackground(drawable);
        imageView.setVisibility(0);
        c23215Az7.A01.setVisibility(8);
        View view2 = c23215Az7.A0I;
        View viewA0G3 = AbstractC22353AkE.A0G(view2, R.id._name_removed__res_0x7f0b079f);
        View viewA0G22 = AbstractC22353AkE.A0G(view2, R.id._name_removed__res_0x7f0b0a2a);
        viewA0G3.setOnClickListener(new ViewOnClickListenerC27921DEu(i, 1, viewA0G3, this, msgrQuicksnapAudienceList));
        viewA0G22.setOnClickListener(new ViewOnClickListenerC27921DEu(i, 1, viewA0G22, this, msgrQuicksnapAudienceList));
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ C44C Byn(ViewGroup viewGroup, int i) {
        C24750yX.A0G(viewGroup, 0);
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(C01932._name_removed__res_0x7f1e04f1, viewGroup, false);
        List list = C44C.A0J;
        C24750yX.A0F(viewInflate);
        return new C23215Az7(viewInflate, this);
    }

    @Override // p000X.C4K7
    public void C0G(RecyclerView recyclerView) {
        C24750yX.A0G(recyclerView, 0);
        this.A01 = null;
        A0J(false);
    }
}

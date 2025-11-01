package p000X;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.facebook.messaging.composer.model.ComposerTopSheetOpenParams;
import com.facebook.messaging.extensions.common.ExtensionParams;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.collect.ImmutableList;

/* loaded from: classes6.dex */
public interface EBB {
    void A5a(MediaResource mediaResource);

    void ADI(Integer num, Object obj, String str);

    void BSc(String str);

    void BSd();

    void BdG(Intent intent, int i);

    void BjR(String str);

    void BjT(ExtensionParams extensionParams);

    void Bjc(EnumC147206tq enumC147206tq);

    boolean Bje(C92454Ub c92454Ub);

    void CgE(ComposerTopSheetOpenParams composerTopSheetOpenParams, String str);

    void CqD(CharSequence charSequence, int i, int i2);

    void CqJ(CharSequence charSequence);

    void Cv7(C5QV c5qv, ImmutableList immutableList, String str);

    void CxW(Integer num);

    void CxZ(CharSequence charSequence);

    void Cy2();

    void D0c(String str, Drawable drawable);

    void D4n(int i);

    void D9Y(String str);

    void D9l(ExtensionParams extensionParams);

    void DAZ(View.OnClickListener onClickListener, MigColorScheme migColorScheme, String str, String str2);
}

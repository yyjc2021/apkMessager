package com.facebook.messaging.emoji;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.p116ui.emoji.model.BasicEmoji;
import com.facebook.widget.CustomFrameLayout;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.List;
import p000X.AbstractC07540Bh;
import p000X.AbstractC272018e;
import p000X.AbstractC93744aC;
import p000X.C0DG;
import p000X.C1C4;
import p000X.C23193Ayl;
import p000X.C272118f;
import p000X.C2IP;
import p000X.C37522HsH;
import p000X.C40613JLe;
import p000X.C40614JLf;
import p000X.C56642gE;
import p000X.InterfaceC77103i2;

/* loaded from: classes8.dex */
public class MessengerEmojiColorPickerView extends CustomFrameLayout {
    public int A00;
    public C37522HsH A01;
    public C40613JLe A02;
    public InterfaceC77103i2 A03;

    public MessengerEmojiColorPickerView(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        super(context, attributeSet, i);
        A00();
    }

    private void A00() throws Resources.NotFoundException {
        this.A01 = (C37522HsH) AbstractC272018e.A05(114859);
        this.A03 = (InterfaceC77103i2) C272118f.A01(66287);
        A0T(C01932._name_removed__res_0x7f1e0425);
        Resources resources = getResources();
        C37522HsH.A00(this.A01, C0DG.A00(-16089857, 0.3f));
        Context context = getContext();
        AbstractC93744aC.A17(context);
        C37522HsH c37522HsH = this.A01;
        ImmutableList.Builder builder = ImmutableList.builder();
        BasicEmoji basicEmojiA03 = C2IP.A03((C2IP) this.A03, C56642gE.A02(128077, 0));
        Preconditions.checkNotNull(basicEmojiA03);
        ImmutableList immutableListA02 = C1C4.A02(builder, this.A03.Alf(basicEmojiA03));
        List list = c37522HsH.A08;
        list.clear();
        list.addAll(immutableListA02);
        c37522HsH.A07();
        this.A01.A03 = new C40614JLf(this);
        this.A00 = resources.getDimensionPixelOffset(C01882._name_removed__res_0x7f19000d);
        RecyclerView recyclerView = (RecyclerView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b12c7);
        recyclerView.A1G(new GridLayoutManager(context, false, 3, 1));
        recyclerView.A1E(new C23193Ayl(this, 2));
        recyclerView.A19(this.A01);
    }

    public MessengerEmojiColorPickerView(Context context) throws Resources.NotFoundException {
        super(context);
        A00();
    }

    public MessengerEmojiColorPickerView(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        A00();
    }
}

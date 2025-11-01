package p000X;

import android.content.res.Resources;
import android.view.View;
import com.facebook.xapp.messaging.message.multiselect.event.DeleteBulkDeleteMessageEvent;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.TlE, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59270TlE implements InterfaceC60126U9q {

    /* renamed from: $t */
    public final int f3414$t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;

    public C59270TlE(View view, C146776t8 c146776t8, C137236bs c137236bs, C167247rx c167247rx, C7JH c7jh, int i, long j) {
        this.f3414$t = i;
        this.A02 = c146776t8;
        this.A05 = c167247rx;
        this.A03 = view;
        this.A04 = c7jh;
        this.A00 = j;
        this.A01 = c137236bs;
    }

    @Override // p000X.InterfaceC60126U9q
    public void Bzs(Exception exc) {
        int i = this.f3414$t;
        C146776t8 c146776t8 = (C146776t8) this.A02;
        Integer num = i != 0 ? C0RG.A01 : C0RG.A00;
        C7JH c7jh = (C7JH) this.A04;
        c146776t8.A01(num, c7jh.A00, c7jh.A01, this.A00);
    }

    @Override // p000X.InterfaceC60126U9q
    public void Bzt() throws Resources.NotFoundException {
        int i = this.f3414$t;
        C146776t8 c146776t8 = (C146776t8) this.A02;
        View view = (View) this.A03;
        C7JH c7jh = (C7JH) this.A04;
        c146776t8.A00(view, i != 0 ? C0RG.A01 : C0RG.A00, c7jh.A02.size(), c7jh.A00, c7jh.A01, this.A00);
        C137236bs c137236bs = (C137236bs) this.A01;
        List list = c7jh.A03;
        C24750yX.A0G(list, 0);
        DeleteBulkDeleteMessageEvent deleteBulkDeleteMessageEvent = new DeleteBulkDeleteMessageEvent();
        deleteBulkDeleteMessageEvent.A00 = list;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC167517se.A02(c137236bs, deleteBulkDeleteMessageEvent);
    }
}

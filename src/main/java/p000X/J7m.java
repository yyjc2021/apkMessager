package p000X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$layout.C01932;
import com.google.common.base.Preconditions;

/* loaded from: classes8.dex */
public final class J7m {
    public Context A00;
    public LayoutInflater A01;
    public ViewGroup A02;
    public InterfaceC09790Ms A03;
    public InterfaceC09790Ms A04;
    public InterfaceC09790Ms A05;
    public InterfaceC09790Ms A06;
    public InterfaceC09790Ms A07;
    public InterfaceC09790Ms A08;
    public InterfaceC09790Ms A09;
    public InterfaceC09790Ms A0A;
    public InterfaceC09790Ms A0B;
    public InterfaceC09790Ms A0C;
    public InterfaceC09790Ms A0D;
    public FbUserSession A0E;
    public C45761zk A0F;

    public ImageView A00() {
        ImageView imageView = (ImageView) this.A05.A3k();
        if (imageView == null) {
            return (ImageView) this.A01.inflate(C01932._name_removed__res_0x7f1e0759, this.A02, false);
        }
        Preconditions.checkState(AbstractC36440HSv.A1V(imageView));
        return imageView;
    }
}

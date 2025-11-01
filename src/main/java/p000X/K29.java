package p000X;

import android.content.ClipboardManager;
import android.text.Editable;
import android.view.MenuItem;
import com.facebook.orca.R;
import com.facebook.widget.text.BetterEditTextView;

/* loaded from: classes8.dex */
public final class K29 implements InterfaceC44202Ksk {

    /* renamed from: $t */
    public final int f2341$t;
    public final Object A00;

    public K29(Object obj, int i) {
        this.f2341$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00eb  */
    @Override // p000X.InterfaceC44202Ksk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onMenuItemClick(MenuItem menuItem) {
        String str;
        BetterEditTextView betterEditTextView;
        BetterEditTextView betterEditTextView2;
        BetterEditTextView betterEditTextView3;
        if (this.f2341$t != 0) {
            C40238J6b c40238J6b = (C40238J6b) this.A00;
            int itemId = menuItem.getItemId();
            InterfaceC44613KzX interfaceC44613KzX = c40238J6b.A0B;
            if (interfaceC44613KzX == null) {
                return false;
            }
            if (itemId == R.id._name_removed__res_0x7f0b0a6c) {
                return interfaceC44613KzX.BQL();
            }
            if (itemId == R.id._name_removed__res_0x7f0b08f4) {
                return interfaceC44613KzX.BQJ();
            }
            if (itemId == R.id._name_removed__res_0x7f0b1385) {
                C272118f.A01(148084);
                return interfaceC44613KzX.BQr();
            }
            if (itemId == R.id._name_removed__res_0x7f0b145f) {
                return interfaceC44613KzX.BQy();
            }
            if (itemId == R.id._name_removed__res_0x7f0b073c) {
                return interfaceC44613KzX.BQj();
            }
            if (itemId == R.id._name_removed__res_0x7f0b00b1) {
                return interfaceC44613KzX.BPu();
            }
            if (itemId == R.id._name_removed__res_0x7f0b1407) {
                return interfaceC44613KzX.BQt();
            }
            return false;
        }
        C24750yX.A0G(menuItem, 0);
        if (menuItem.getItemId() == R.id._name_removed__res_0x7f0b11df) {
            C38995IeE c38995IeE = (C38995IeE) this.A00;
            BetterEditTextView betterEditTextView4 = c38995IeE.A02;
            str = "editText";
            if (betterEditTextView4 != null) {
                Editable text = betterEditTextView4.getText();
                C24750yX.A0C(text);
                if (text.length() != 0) {
                    BetterEditTextView betterEditTextView5 = c38995IeE.A02;
                    if (betterEditTextView5 != null) {
                        if (betterEditTextView5.hasSelection()) {
                            betterEditTextView3 = c38995IeE.A02;
                            if (betterEditTextView3 != null) {
                                Editable text2 = betterEditTextView3.getText();
                                BetterEditTextView betterEditTextView6 = c38995IeE.A02;
                                if (betterEditTextView6 != null) {
                                    int selectionStart = betterEditTextView6.getSelectionStart();
                                    BetterEditTextView betterEditTextView7 = c38995IeE.A02;
                                    if (betterEditTextView7 != null) {
                                        CharSequence charSequenceSubSequence = text2.subSequence(selectionStart, betterEditTextView7.getSelectionEnd());
                                        ClipboardManager clipboardManager = c38995IeE.A00;
                                        if (clipboardManager != null) {
                                            clipboardManager.setText(charSequenceSubSequence);
                                        }
                                        str = "clipboardManager";
                                    }
                                }
                            }
                        } else {
                            BetterEditTextView betterEditTextView8 = c38995IeE.A02;
                            if (betterEditTextView8 != null) {
                                betterEditTextView8.selectAll();
                                betterEditTextView3 = c38995IeE.A02;
                                if (betterEditTextView3 != null) {
                                }
                            }
                        }
                    }
                }
                return false;
            }
        } else if (menuItem.getItemId() == R.id._name_removed__res_0x7f0b11e0) {
            C38995IeE c38995IeE2 = (C38995IeE) this.A00;
            BetterEditTextView betterEditTextView9 = c38995IeE2.A02;
            str = "editText";
            if (betterEditTextView9 != null) {
                Editable text3 = betterEditTextView9.getText();
                C24750yX.A0C(text3);
                if (text3.length() != 0) {
                    BetterEditTextView betterEditTextView10 = c38995IeE2.A02;
                    if (betterEditTextView10 != null) {
                        if (betterEditTextView10.hasSelection()) {
                            betterEditTextView2 = c38995IeE2.A02;
                            if (betterEditTextView2 != null) {
                                Editable text4 = betterEditTextView2.getText();
                                BetterEditTextView betterEditTextView11 = c38995IeE2.A02;
                                if (betterEditTextView11 != null) {
                                    int selectionStart2 = betterEditTextView11.getSelectionStart();
                                    BetterEditTextView betterEditTextView12 = c38995IeE2.A02;
                                    if (betterEditTextView12 != null) {
                                        CharSequence charSequenceSubSequence2 = text4.subSequence(selectionStart2, betterEditTextView12.getSelectionEnd());
                                        ClipboardManager clipboardManager2 = c38995IeE2.A00;
                                        if (clipboardManager2 != null) {
                                            clipboardManager2.setText(charSequenceSubSequence2);
                                            BetterEditTextView betterEditTextView13 = c38995IeE2.A02;
                                            if (betterEditTextView13 != null) {
                                                Editable text5 = betterEditTextView13.getText();
                                                BetterEditTextView betterEditTextView14 = c38995IeE2.A02;
                                                if (betterEditTextView14 != null) {
                                                    int selectionStart3 = betterEditTextView14.getSelectionStart();
                                                    BetterEditTextView betterEditTextView15 = c38995IeE2.A02;
                                                    if (betterEditTextView15 != null) {
                                                        text5.delete(selectionStart3, betterEditTextView15.getSelectionEnd());
                                                        return false;
                                                    }
                                                }
                                            }
                                        } else {
                                            str = "clipboardManager";
                                        }
                                    }
                                }
                            }
                        } else {
                            BetterEditTextView betterEditTextView16 = c38995IeE2.A02;
                            if (betterEditTextView16 != null) {
                                betterEditTextView16.selectAll();
                                betterEditTextView2 = c38995IeE2.A02;
                                if (betterEditTextView2 != null) {
                                }
                            }
                        }
                    }
                }
                return false;
            }
        } else {
            str = "editText";
            if (menuItem.getItemId() == R.id._name_removed__res_0x7f0b11e3) {
                BetterEditTextView betterEditTextView17 = ((C38995IeE) this.A00).A02;
                if (betterEditTextView17 != null) {
                    betterEditTextView17.selectAll();
                    return true;
                }
            } else {
                int itemId2 = menuItem.getItemId();
                C38995IeE c38995IeE3 = (C38995IeE) this.A00;
                if (itemId2 == R.id._name_removed__res_0x7f0b11e2) {
                    ClipboardManager clipboardManager3 = c38995IeE3.A00;
                    if (clipboardManager3 != null) {
                        CharSequence text6 = clipboardManager3.getText();
                        if (text6 == null || text6.length() == 0) {
                            return false;
                        }
                        BetterEditTextView betterEditTextView18 = c38995IeE3.A02;
                        if (betterEditTextView18 != null) {
                            int selectionStart4 = betterEditTextView18.getSelectionStart();
                            BetterEditTextView betterEditTextView19 = c38995IeE3.A02;
                            if (betterEditTextView19 != null) {
                                Editable text7 = betterEditTextView19.getText();
                                C24750yX.A0C(text7);
                                if (text7.length() == 0) {
                                    BetterEditTextView betterEditTextView20 = c38995IeE3.A02;
                                    if (betterEditTextView20 != null) {
                                        betterEditTextView20.setText(text6);
                                        BetterEditTextView betterEditTextView21 = c38995IeE3.A02;
                                        if (betterEditTextView21 != null) {
                                            AbstractC36438HSt.A1E(betterEditTextView21);
                                            return true;
                                        }
                                    }
                                } else {
                                    BetterEditTextView betterEditTextView22 = c38995IeE3.A02;
                                    if (betterEditTextView22 != null) {
                                        if (betterEditTextView22.hasSelection()) {
                                            BetterEditTextView betterEditTextView23 = c38995IeE3.A02;
                                            if (betterEditTextView23 != null) {
                                                Editable text8 = betterEditTextView23.getText();
                                                BetterEditTextView betterEditTextView24 = c38995IeE3.A02;
                                                if (betterEditTextView24 != null) {
                                                    text8.delete(selectionStart4, betterEditTextView24.getSelectionEnd());
                                                    betterEditTextView = c38995IeE3.A02;
                                                    if (betterEditTextView != null) {
                                                    }
                                                }
                                            }
                                        } else {
                                            betterEditTextView = c38995IeE3.A02;
                                            if (betterEditTextView != null) {
                                                Editable text9 = betterEditTextView.getText();
                                                BetterEditTextView betterEditTextView25 = c38995IeE3.A02;
                                                if (betterEditTextView25 != null) {
                                                    text9.insert(betterEditTextView25.getSelectionStart(), text6);
                                                    return false;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    JMV jmv = c38995IeE3.A01;
                    if (jmv == null) {
                        str = "richTextActionMenuHandler";
                    } else {
                        BetterEditTextView betterEditTextView26 = c38995IeE3.A02;
                        if (betterEditTextView26 != null) {
                            betterEditTextView26.getEditableText();
                            BetterEditTextView betterEditTextView27 = c38995IeE3.A02;
                            if (betterEditTextView27 != null) {
                                betterEditTextView27.getSelectionStart();
                                BetterEditTextView betterEditTextView28 = c38995IeE3.A02;
                                if (betterEditTextView28 != null) {
                                    betterEditTextView28.getSelectionEnd();
                                    C273418w.A0G(((C6TI) C273418w.A0D(jmv.A00)).A00);
                                    return false;
                                }
                            }
                        }
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
